plugins {
    id("com.android.library")
    // AGP 9+ built-in Kotlin
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.android.purebilibili.designsystem"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }

    testOptions {
        unitTests.all {
            it.useJUnitPlatform()
        }
        unitTests.isReturnDefaultValues = true
    }

    lint {
        abortOnError = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
    }
}

composeCompiler {
    stabilityConfigurationFiles.add(
        rootProject.layout.projectDirectory.file("compose_stability.conf")
    )
}

dependencies {
    api(project(":design-tokens"))
    api(platform(libs.androidx.compose.bom))
    api("androidx.compose.ui:ui")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.11.0")
    api("androidx.compose.foundation:foundation")
    api("androidx.compose.animation:animation")
    api(project(":material-icons"))
<<<<<<< HEAD
    api("androidx.compose.material3:material3:1.5.0-alpha29")
    api("dev.chrisbanes.haze:haze:2.0.1")
    api("dev.chrisbanes.haze:haze-blur:2.0.1")
    implementation("dev.chrisbanes.haze:haze-blur-materials:2.0.1")
=======
    api("androidx.compose.material3:material3")
    api("dev.chrisbanes.haze:haze:2.3.0")
    api("dev.chrisbanes.haze:haze-blur:2.3.0")
    implementation("dev.chrisbanes.haze:haze-blur-materials:2.3.0")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    implementation("io.github.alexzhirkevich:cupertino:0.1.0-alpha04")
    api(libs.miuix.ui)
    api(libs.miuix.icons)
    // Shared liquid value controls render a safe sibling track backdrop.
    implementation(libs.miuix.blur)
    implementation(libs.miuix.material)
    implementation(libs.miuix.preference)
    // ModalBottomSheet/Dialog 侧边预测返回：与 app 内 NavigationBackHandler 同栈。
    implementation(libs.androidx.navigationevent.compose)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    testImplementation(libs.junit)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    testImplementation(libs.junit)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    testImplementation(libs.junit)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    testImplementation(libs.junit)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.2")
    testRuntimeOnly("org.junit.vintage:junit-vintage-engine:5.10.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.10.2")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5:${libs.versions.kotlin.get()}")
}
