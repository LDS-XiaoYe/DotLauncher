plugins {
    id("com.android.application")
}

android {
    namespace = "dev.dotshortcut.launch"
    compileSdk = 35

    defaultConfig {
        applicationId = "dev.dotshortcut.launch"
        minSdk = 23
        targetSdk = 35
        versionCode = 4
        versionName = "1.3"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}
