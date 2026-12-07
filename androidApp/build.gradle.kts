import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_11
    }
}
dependencies {
    implementation(project(":shared"))

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtimeCompose)
    implementation(libs.compose.runtime)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.ui)

    implementation(libs.compose.uiToolingPreview)
    debugImplementation(libs.compose.uiTooling)
}

android {
    namespace = "com.ahsash.elderassist"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.ahsash.elderassist"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"

        // Optional AI features (Lost rescue, Help). A blank or missing key leaves them inert, and
        // the app still guides step by step. Keys are read from .env or local.properties, both
        // gitignored, and are never committed or hardcoded. .env wins if both set the same key.
        val secrets = Properties()
        rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use { secrets.load(it) }
        rootProject.file(".env").takeIf { it.exists() }?.readLines()?.forEach { line ->
            val trimmed = line.trim()
            if (trimmed.isEmpty() || trimmed.startsWith("#") || !trimmed.contains("=")) return@forEach
            val key = trimmed.substringBefore("=").trim()
            val value = trimmed.substringAfter("=").trim().removeSurrounding("\"")
            when (key) {
                "ANTHROPIC_API_KEY" -> secrets.setProperty("llmApiKey", value)
                "OPENAI_API_KEY" -> secrets.setProperty("openAiApiKey", value)
            }
        }
        buildConfigField("String", "LLM_API_KEY", "\"${secrets.getProperty("llmApiKey", "")}\"")
        buildConfigField("String", "OPENAI_API_KEY", "\"${secrets.getProperty("openAiApiKey", "")}\"")
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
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
    buildFeatures {
        compose = true
        buildConfig = true
    }
}