/*
 * Adapted from https://github.com/bin0culars/bin0culars-patches/blob/aea9ad39f2980b13fd3c91784667bf092015d017/patches/src/main/kotlin/app/bin0culars/patches/reddit/layout/suspensionbanner/Fingerprints.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.bin0culars.patches.reddit.layout.suspensionbanner

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.instanceOf

object ShouldShowSuspendedBannerFingerprint : Fingerprint(
    returnType = "Ljava/lang/Object;",
    parameters = listOf("Lkotlin/coroutines/jvm/internal/ContinuationImpl;"),
    filters = listOf(
        instanceOf("Lcom/reddit/safety/appeals/usersuspended/UserSuspendedBannerUtilImpl\$shouldShowSuspendedBanner\$1;"),
    ),
)
