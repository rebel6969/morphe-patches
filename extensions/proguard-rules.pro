-dontobfuscate
-dontoptimize
-keepattributes *
# From AGP 9.2 the wildcard above no longer matches the RuntimeInvisible attributes, so it would
# quietly stop keeping them once the Morphe settings plugin brings that AGP in. Naming them
# alongside it changes nothing today and keeps them when the wildcard stops covering them.
#
# Measured on 2026-09-07: with and without these three lines the R8 output is byte for byte the
# same, so nothing changes until the AGP that needs them arrives. Replacing the wildcard outright
# was tried and put back, because nothing here can run the resulting DEX to show what a named
# list would have dropped.
-keepattributes RuntimeInvisibleAnnotations,RuntimeInvisibleParameterAnnotations
-keepattributes RuntimeInvisibleTypeAnnotations
# Extension classes are called from injected target bytecode and by reflection.
# Keep the extension namespace intact while allowing unrelated Morphe classes to shrink.
-keep class app.hushtelegram.extension.** {
  *;
}
# Proguard can strip away kotlin intrinsics methods that are used by extension Kotlin code. Unclear why.
-keep class kotlin.jvm.internal.Intrinsics {
    public static *;
}
-dontwarn javax.lang.model.element.Modifier

# Official Reddit extension rules; original notices retained in imported source.
-dontobfuscate
-dontoptimize
-keepattributes *
-keep class app.morphe.** {
  *;
}
-keep class com.google.** {
  *;
}
# QuackJS. It uses no reflection, so this is likely not needed and R8 could shrink it.
# Kept for now until the library is tested with shrinking.
-keep class meow.nyx.** {
  *;
}
-dontwarn java.lang.reflect.AnnotatedType
-dontwarn javax.lang.model.element.Modifier

# Community extensions are reached by injected bytecode, not the build-time manifest.
-keep class app.rebel6969.redditpatch.extension.** { *; }
-keep class io.github.bryceaspringfield.morphe.extension.** { *; }
-keep class app.userinsights.extension.** { *; }
-keep class app.rebel6969.proteus.extension.** { *; }
-keep class dev.jkcarino.extension.** { *; }
-keep class dev.rebel6969.redsave.extension.** { *; }
-keep class dev.alastorkaneki.morphe.extension.reddit.** { *; }
-keep class app.pomee4.extension.commentswipe.** { *; }
-keep class io.github.sabopura.morphe.extension.reddit.** { *; }
-keep class app.proxypatches.extension.** { *; }
-keep class io.github.warleysr.nsfwblocker.extension.** { *; }

# Truecaller helpers and Heval Controls are called from injected smali and reflection.
-keep class app.template.extension.** { *; }
