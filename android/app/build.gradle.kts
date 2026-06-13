plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.mylynxapp"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.mylynxapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    signingConfigs {
        create("release") {
            storeFile = file("release-key.keystore")
            storePassword = "release"
            keyAlias = "release-key-alias"
            keyPassword = "release-key-password"
        }
    }

    buildTypes {
        debug {
            isDebuggable = true
            applicationIdSuffix = ".debug"
        }
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    buildFeatures {
        buildConfig = true
        compose = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    implementation("com.squareup.retrofit2:retrofit:2.11.0")

    // lynx dependencies
    implementation("org.lynxsdk.lynx:lynx:3.6.0")
    implementation("org.lynxsdk.lynx:lynx-jssdk:3.6.0")
    implementation("org.lynxsdk.lynx:lynx-trace:3.6.0")
    implementation("org.lynxsdk.lynx:primjs:3.6.1")

    // integrating image-service
    implementation("org.lynxsdk.lynx:lynx-service-image:3.6.0")

    // image-service dependencies
    implementation("com.facebook.fresco:fresco:2.3.0")
    implementation("com.facebook.fresco:animated-gif:2.3.0")
    implementation("com.facebook.fresco:animated-webp:2.3.0")
    implementation("com.facebook.fresco:webpsupport:2.3.0")
    implementation("com.facebook.fresco:animated-base:2.3.0")

    // integrating log-service
    implementation("org.lynxsdk.lynx:lynx-service-log:3.6.0")

    // integrating http-service
    implementation("org.lynxsdk.lynx:lynx-service-http:3.6.0")

    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // devtool dependencies
    implementation("org.lynxsdk.lynx:lynx-devtool:3.6.0")
    implementation("org.lynxsdk.lynx:lynx-service-devtool:3.6.0")

    // xelement dependencies
    implementation("org.lynxsdk.lynx:xelement:3.6.0")
    implementation("org.lynxsdk.lynx:xelement-input:3.6.0")
}