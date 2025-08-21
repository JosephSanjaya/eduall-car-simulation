plugins {
    alias(libs.plugins.sjy.app)
    alias(libs.plugins.sjy.compose)
}

android {
    namespace = "com.eduall.carsimulation"

    defaultConfig {
        applicationId = "com.eduall.carsimulation"
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(project(":core"))
    implementation(project(":features:body"))
    implementation(project(":features:engine"))
    implementation(project(":features:paint"))
}
