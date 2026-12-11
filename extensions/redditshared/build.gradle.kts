import com.android.build.api.dsl.ApplicationExtension

extension {
    name = "extensions/redditshared.mpe"
}

dependencies {
    implementation(project(":extensions:redditshared:library"))
}

configure<ApplicationExtension> {
    namespace = "app.morphe.extension"
    compileSdk = 37

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
