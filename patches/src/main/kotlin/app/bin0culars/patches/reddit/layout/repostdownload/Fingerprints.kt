/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/patches/src/main/kotlin/app/bin0culars/patches/reddit/layout/repostdownload/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.patches.reddit.layout.repostdownload

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.InstructionLocation.MatchAfterWithin
import app.morphe.patcher.opcode
import app.morphe.patcher.resource.ResourceType
import app.morphe.patcher.resourceLiteral
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.Opcode

internal const val EXTENSION_CLASS = "Lapp/bin0culars/extension/reddit/RepostDownloadPatch;"

object ActionBarActionToStringFingerprint : Fingerprint(
    name = "toString",
    returnType = "Ljava/lang/String;",
    parameters = emptyList(),
    filters = listOf(string("ActionBarAction(contentDescription=")),
)

object ActionBarSlotsFingerprint : Fingerprint(
    name = "<clinit>",
    returnType = "V",
    filters = listOf(string("actionBar_repost_button")),
)

object DownloadIconFingerprint : Fingerprint(
    filters = listOf(
        opcode(Opcode.SGET_OBJECT),
        resourceLiteral(
            ResourceType.STRING,
            "content_description_download_from_share",
            location = MatchAfterWithin(3),
        ),
    ),
)
