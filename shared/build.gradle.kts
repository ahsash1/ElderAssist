import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// Pure-Kotlin guidance core. No UI framework and no platform APIs, so the exact same
// engine runs inside the Android accessibility service AND in the browser demo (webDemo/).
plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
}

kotlin {
    // Fast JVM unit tests (./gradlew :shared:jvmTest).
    jvm()

    android {
        namespace = "com.ahsash.elderassist.shared"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
    }

    // Browser build of the same engine, used by the web "practice phone" demo.
    js {
        outputModuleName = "elderassist-core"
        browser()
        binaries.library()
        generateTypeScriptDefinitions()
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.coroutinesCore)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
