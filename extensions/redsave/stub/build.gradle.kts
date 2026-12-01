plugins {
    id(libs.plugins.android.library.get().pluginId)
}

android {
    namespace = "dev.rebel6969.redsave.extension"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
