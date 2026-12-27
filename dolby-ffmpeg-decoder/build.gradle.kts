plugins {
    id("com.android.library")
}

android {
    namespace = "androidx.media3.decoder.ffmpeg"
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
        consumerProguardFiles("consumer-rules.pro")

        ndk {
            abiFilters += "arm64-v8a"
        }
    }

    sourceSets {
        getByName("main") {
            jniLibs.srcDir("src/main/jniLibs")
        }
    }
}

dependencies {
<<<<<<< HEAD
    val media3Version = "1.11.1"
=======
    val media3Version = "1.11.2"
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    api("androidx.media3:media3-decoder:$media3Version")
    implementation("androidx.media3:media3-exoplayer:$media3Version")
    implementation("androidx.annotation:annotation:1.9.1")
    compileOnly("org.checkerframework:checker-qual:3.49.5")
}
