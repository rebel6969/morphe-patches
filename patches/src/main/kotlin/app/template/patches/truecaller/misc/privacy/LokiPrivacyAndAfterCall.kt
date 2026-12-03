/*
 * Adapted from https://github.com/lokesh-sparrow/loki-patches (GPL-3.0-or-later).
 * Copyright (C) 2026 Lokesh Sparrow. Integrated with Heval Controls by Rebel6969.
 */
package app.template.patches.truecaller.misc.privacy

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.patch.PatchException
import app.template.patches.shared.hevalcontrols.HevalFeature
import app.template.patches.shared.hevalcontrols.addHevalGate
import app.template.patches.shared.hevalcontrols.featurePatch
import app.template.patches.shared.addInstructionsWithLabelsChecked
import app.template.patches.truecaller.controls.TruecallerControlsCategory
import app.template.patches.truecaller.controls.truecallerControls

private val exactSearchReport = Fingerprint(
    returnType = "V",
    strings = listOf("ExtraSearchTerm", "ExtraIsInPhonebookContact", "ExactSearchLoggerWorker"),
)

@Suppress("unused")
val privateNumberSearchesPatch = truecallerControls.featurePatch(
    HevalFeature(
        id = "truecaller.private_number_searches",
        name = "Private number searches",
        description = "Stops reporting number searches to the person searched.",
        category = TruecallerControlsCategory.PRIVACY,
    ),
) { exactSearchReport.method.addHevalGate("truecaller.private_number_searches") { "return-void" } }

private fun afterCallActivity(type: String) = Fingerprint(
    definingClass = type, name = "onCreate", returnType = "V",
    parameters = listOf("Landroid/os/Bundle;"),
)
private val fullAfterCall = afterCallActivity("Lcom/truecaller/acs/ui/fullscreen/AfterCallScreenActivity;")
private val popupAfterCall = afterCallActivity("Lcom/truecaller/acs/ui/popup/AfterCallPopupActivity;")

@Suppress("unused")
val hideAllAfterCallPatch = truecallerControls.featurePatch(
    HevalFeature(
        id = "truecaller.hide_all_after_call",
        name = "Hide all after-call screens",
        description = "Hides the after-call screen for all calls, including missed calls and unknown numbers.",
        category = TruecallerControlsCategory.CALL_SCREEN,
    ),
) {
    val services = mutableListOf<app.morphe.patcher.util.proxy.mutableTypes.MutableClass>()
    classDefForEach { if ("Lcom/truecaller/acs/AfterCallScreen;" in it.interfaces) services += mutableClassDefBy(it) }
    if (services.size != 1) throw PatchException("Expected one AfterCallScreen implementation, found ${services.size}")
    val entries = services.single().methods.filter {
        it.returnType == "V" && it.name != "<init>" && it.implementation != null &&
            (it.parameterTypes.isEmpty() || it.parameterTypes.map(CharSequence::toString) == listOf("Lcom/truecaller/acs/data/AfterCallHistoryEvent;"))
    }
    if (entries.isEmpty()) throw PatchException("No after-call show methods")
    entries.forEach { it.addHevalGate("truecaller.hide_all_after_call") { "return-void" } }
    // finish before rendering, then preserve Activity.onCreate and its required super call.
    listOf(fullAfterCall, popupAfterCall).forEach { fp ->
        fp.method.addHevalGate("truecaller.hide_all_after_call") {
            "invoke-virtual {p0}, Landroid/app/Activity;->finish()V"
        }
    }
}
