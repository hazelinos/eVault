plugins {
    id("com.android.application")
}

android {
    namespace = "id.feezet.efauth"
    compileSdk = 35

    defaultConfig {
        applicationId = "id.feezet.efauth"
        minSdk = 26
        targetSdk = 35
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        versionCode = 35
        versionName = "1.5.1"
    }

    signingConfigs {
        create("evaultStable") {
            val keyFile = rootProject.file("signing/evault-debug.jks")
            if (keyFile.exists()) {
                storeFile = keyFile
                storePassword = "android"
                keyAlias = "androiddebugkey"
                keyPassword = "android"
            }
        }
    }

    buildTypes {
        getByName("debug") {
            val keyFile = rootProject.file("signing/evault-debug.jks")
            if (keyFile.exists()) signingConfig = signingConfigs.getByName("evaultStable")
        }
    }
}

dependencies {
    implementation("org.apache.commons:commons-compress:1.27.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    implementation("androidx.core:core:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity:1.10.1")
    implementation("androidx.documentfile:documentfile:1.0.1")
}
