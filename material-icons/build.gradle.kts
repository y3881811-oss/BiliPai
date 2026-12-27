plugins {
    id("com.android.library")
}

android {
    namespace = "com.android.purebilibili.materialicons"
<<<<<<< HEAD
    compileSdk { version = release(37) { minorApiLevel = 0 } }
=======
    compileSdk { version = release(37) { minorApiLevel = 2 } }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    defaultConfig { minSdk = 26 }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    kotlin { jvmToolchain(21) }
}

dependencies {
    api(platform(libs.androidx.compose.bom))
    api("androidx.compose.material:material-icons-core:1.7.8")
}
