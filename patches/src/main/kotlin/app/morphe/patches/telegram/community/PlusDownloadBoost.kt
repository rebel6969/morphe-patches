/*
 * Copyright 2026 Rebel6969 contributors.
 * Adapted from https://github.com/rushiranpise/morphe-patches at 13b8a3d714ab048101da69a358f42ac7932c34e9 (GPL-3.0).
 * Extends HushTelegram's existing download switch and preserves Telegram's small-piece fallback.
 */
package app.morphe.patches.telegram.community

import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.patch.BytecodePatchContext
import app.morphe.patcher.util.smali.ExternalLabel
import app.morphe.patches.shared.compat.AppCompatibilities
import app.morphe.patches.telegram.misc.downloadspeed.DOWNLOAD_SPEED
import app.morphe.patches.telegram.misc.downloadspeed.LOAD_OPERATION
import app.morphe.patches.telegram.misc.extension.localRegisterCount
import app.morphe.patches.telegram.misc.extension.requireThisIntact
import app.morphe.util.addInstructionsAtControlFlowLabel
import app.morphe.util.names.origName
import app.morphe.util.names.tgMutableClassDefBy
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.WideLiteralInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference

private const val MAX_FILE_SIZE_BYTES = 2_097_152_000L

internal fun BytecodePatchContext.applyPlusDownloadBoost() {
    if (packageMetadata.packageName != AppCompatibilities.PLUS_PACKAGE) return
    val owner = tgMutableClassDefBy(LOAD_OPERATION)
    val method = communityMethod(LOAD_OPERATION, "updateParams", "V")
    val body = method.implementation!!.instructions.toList()
    val returns = body.withIndex()
        .filter { it.value.opcode == Opcode.RETURN_VOID }.map { it.index }
    check(returns.isNotEmpty()) { "Plus downloads: no return in updateParams" }
    check(method.localRegisterCount() >= 1) { "Plus downloads: no scratch register" }
    method.requireThisIntact("Plus download boost", returns)

    fun fieldByOrigName(name: String, vararg allowedTypes: String): FieldReference =
        owner.fields.singleOrNull { it.origName == name && it.type in allowedTypes }
            ?: error("Plus downloads: missing unique $LOAD_OPERATION->$name (${allowedTypes.joinToString("/")})")

    val forceSmallChunk = fieldByOrigName("forceSmallChunk", "Z")
    val downloadChunkSizeBig = fieldByOrigName("downloadChunkSizeBig", "I")
    val maxDownloadRequests = fieldByOrigName("maxDownloadRequests", "I", "B")
    val maxDownloadRequestsBig = fieldByOrigName("maxDownloadRequestsBig", "I", "B")

    val maxCdnParts: FieldReference = owner.fields.singleOrNull { it.origName == "maxCdnParts" && it.type == "I" }
        ?: run {
            val limitIndex = body.indexOfLast {
                (it as? WideLiteralInstruction)?.wideLiteral == MAX_FILE_SIZE_BYTES
            }
            check(limitIndex >= 0) { "Plus downloads: missing maxCdnParts field and 2 GiB limit calculation" }
            body.subList(limitIndex + 1, body.size)
                .firstNotNullOfOrNull { insn ->
                    if (insn.opcode != Opcode.IPUT) return@firstNotNullOfOrNull null
                    val ref = (insn as? ReferenceInstruction)?.reference as? FieldReference ?: return@firstNotNullOfOrNull null
                    ref.takeIf { it.definingClass == owner.type && it.type == "I" }
                }
                ?: error("Plus downloads: missing maxCdnParts store after 2 GiB limit calculation")
        }

    val putMaxReq = if (maxDownloadRequests.type == "B") "iput-byte" else "iput"
    val putMaxReqBig = if (maxDownloadRequestsBig.type == "B") "iput-byte" else "iput"

    val code = """
        const/4 v0, 0x0
        invoke-static {v0}, $DOWNLOAD_SPEED->fast(Z)Z
        move-result v0
        if-eqz v0, :rebel_download_done
        iget-boolean v0, p0, $forceSmallChunk
        if-nez v0, :rebel_download_done
        const/high16 v0, 0x100000
        iput v0, p0, $downloadChunkSizeBig
        const/16 v0, 0xc
        $putMaxReq v0, p0, $maxDownloadRequests
        $putMaxReqBig v0, p0, $maxDownloadRequestsBig
        const/16 v0, 0x7d0
        iput v0, p0, $maxCdnParts
    """.trimIndent()
    for (index in returns.asReversed()) {
        method.addInstructionsAtControlFlowLabel(index, code,
            ExternalLabel("rebel_download_done", method.getInstruction(index)))
    }
}
