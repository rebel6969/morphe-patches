/* Copyright 2026 Rebel6969. https://github.com/rebel6969/morphe-patches */
package app.rebel6969.reddit.util

import app.morphe.patcher.patch.Compatibility

/** Keep an older implementation selectable only on its supported app versions. */
fun Compatibility.withoutTargetVersion(vararg versions: String) = Compatibility(
    packageName = requireNotNull(packageName),
    name = requireNotNull(name),
    description = description,
    apkFileType = apkFileType,
    appIconColor = appIconColor,
    signatures = signatures,
    targets = targets.filter { it.version !in versions },
    formFactor = formFactor,
)
