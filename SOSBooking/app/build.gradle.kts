plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "uk.ac.plymouth.hkuspace.sosbooking"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "uk.ac.plymouth.hkuspace.sosbooking"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.legacy.support.v4)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.material)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    implementation(libs.kizitonwose.calendar)
    testImplementation(libs.junit)
    coreLibraryDesugaring(libs.desugar.jdk.libs)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}