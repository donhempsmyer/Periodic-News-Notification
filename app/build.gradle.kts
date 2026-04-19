plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "dev.donhempsmyer.hempsmyerdon35"
    compileSdk = 36

    defaultConfig {
        applicationId = "dev.donhempsmyer.hempsmyerdon35"
        minSdk = 24
        targetSdk = 36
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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    implementation("commons-io:commons-io:2.20.0")
    implementation("androidx.work:work-runtime-ktx:2.10.5")
    implementation("com.squareup.picasso:picasso:2.8")
}