plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.android.bilipai.brandmotion"
    compileSdk { version = release(37) { minorApiLevel = 0 } }
    defaultConfig { minSdk = 26 }
    buildFeatures { compose = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    kotlin { jvmToolchain(21) }
}

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
composeCompiler {
    stabilityConfigurationFiles.add(
        rootProject.layout.projectDirectory.file("compose_stability.conf")
    )
}

<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
dependencies {
    api(platform(libs.androidx.compose.bom))
    implementation("androidx.compose.ui:ui")
}
