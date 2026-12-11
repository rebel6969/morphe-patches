/*
 * Adapted from https://github.com/MorpheApp/morphe-patches/blob/711bb376f670d2a8f460582ef2449fbb45eafc81/patches/src/main/kotlin/app/morphe/patches/shared/layout/branding/AddBrandLicensePatch.kt
 * Upstream license and notices: docs/upstream-reddit/.
 * Modified by Rebel6969 for the combined morphe-patches bundle.
 */
package app.rebel6969.reddit.patches.shared.layout.branding

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.rebel6969.reddit.util.inputStreamFromBundledResource
import java.nio.file.Files

/**
 * Copies the license and branding notice files to the target apk.
 */
internal val addLicensePatch = patch {
    execute {
        arrayOf(
            "MORPHE_BRANDING.TXT",
            "MORPHE_LICENSE.TXT",
            "MORPHE_LICENSE_NOTICE.TXT"
        ).forEach { sourceFileName ->
            val inputFileStream = inputStreamFromBundledResource(
                "license",
                sourceFileName
            )!!

            val targetFile = resourceFile(sourceFileName, false).toPath()

            // Check if target file exists and give a more informative error
            // because Files.copy throws an exception if the file already exists.
            if (Files.exists(targetFile)) {
                throw PatchException(
                    "\n\n\n" +
                            "!!!\n" +
                            "!!!\n" +
                            "!!! Provided APK is already modified with Morphe patches\n" +
                            "!!! (File already exists in target app: $sourceFileName)\n" +
                            "!!!\n" +
                            "!!!\n\n"
                )
            }

            Files.copy(inputFileStream, targetFile)
        }
    }
}
