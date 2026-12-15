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
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
composeCompiler {
    stabilityConfigurationFiles.add(
        rootProject.layout.projectDirectory.file("compose_stability.conf")
    )
}

<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
dependencies {
    api(platform(libs.androidx.compose.bom))
    implementation("androidx.compose.ui:ui")
}
