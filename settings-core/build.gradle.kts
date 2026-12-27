plugins {
    id("com.android.library")
    // AGP 9+ built-in Kotlin
}

android {
    namespace = "com.android.purebilibili.settings.core"
    compileSdk {
        version = release(37) {
<<<<<<< HEAD
            minorApiLevel = 0
=======
            minorApiLevel = 2
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    kotlin {
        jvmToolchain(21)
    }

}

dependencies {
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.jetbrains.kotlin:kotlin-test:1.9.22")
}
