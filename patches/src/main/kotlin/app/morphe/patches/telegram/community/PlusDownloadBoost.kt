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
import app.morphe.util.names.TelegramNames
import com.android.tools.smali.dexlib2.Opcode

internal fun BytecodePatchContext.applyPlusDownloadBoost() {
    if (packageMetadata.packageName != AppCompatibilities.PLUS_PACKAGE) return
    val method = communityMethod(LOAD_OPERATION, "updateParams", "V")
    val returns = method.implementation!!.instructions.withIndex()
        .filter { it.value.opcode == Opcode.RETURN_VOID }.map { it.index }
    check(returns.isNotEmpty()) { "Plus downloads: no return in updateParams" }
    check(method.localRegisterCount() >= 1) { "Plus downloads: no scratch register" }
    method.requireThisIntact("Plus download boost", returns)
    // Resolve all field names and descriptors before touching the method. The translation also
    // checks that the target declarations exist in the current app's class pool.
    val code = TelegramNames.tg("""
        const/4 v0, 0x0
        invoke-static {v0}, $DOWNLOAD_SPEED->fast(Z)Z
        move-result v0
        if-eqz v0, :rebel_download_done
        iget-boolean v0, p0, $LOAD_OPERATION->forceSmallChunk:Z
        if-nez v0, :rebel_download_done
        const/high16 v0, 0x100000
        iput v0, p0, $LOAD_OPERATION->downloadChunkSizeBig:I
        const/16 v0, 0xc
        iput v0, p0, $LOAD_OPERATION->maxDownloadRequests:I
        iput v0, p0, $LOAD_OPERATION->maxDownloadRequestsBig:I
        const/16 v0, 0x7d0
        iput v0, p0, $LOAD_OPERATION->maxCdnParts:I
    """)
    for (index in returns.asReversed()) {
        method.addInstructionsAtControlFlowLabel(index, code,
            ExternalLabel("rebel_download_done", method.getInstruction(index)))
    }
}
