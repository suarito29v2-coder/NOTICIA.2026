import java.net.URI
import java.util.Base64
import java.util.Properties
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.serialization")
}

val localConfig = Properties().apply {
    val configFile = rootProject.file("local.properties")
    if (configFile.isFile) configFile.inputStream().use { load(it) }
}

val projectUrl = localConfig.getProperty("SUPABASE_URL", "").trim().trimEnd('/')
val publicKey = localConfig.getProperty("SUPABASE_KEY", "").trim()

if (projectUrl.isNotEmpty()) {
    val endpoint = runCatching { URI(projectUrl) }.getOrNull()
    require(
        endpoint?.scheme == "https" && endpoint.host != null && endpoint.userInfo == null &&
            endpoint.path.isEmpty() && endpoint.query == null && endpoint.fragment == null
    ) { "SUPABASE_URL debe ser la URL base HTTPS del proyecto." }
}

if (publicKey.isNotEmpty()) {
    val jwtSegments = publicKey.split('.')
    val isLegacyAnon = jwtSegments.size == 3 &&
        jwtSegments.all { it.matches(Regex("[A-Za-z0-9_-]+")) } &&
        runCatching {
            val payload = String(Base64.getUrlDecoder().decode(jwtSegments[1]), Charsets.UTF_8)
            val roleClaims = Regex(""""role"\s*:\s*"([^"]+)"""").findAll(payload).toList()
            roleClaims.singleOrNull()?.groupValues?.get(1) == "anon"
        }.getOrDefault(false)
    require(publicKey.matches(Regex("sb_publishable_[A-Za-z0-9_-]+")) || isLegacyAnon) {
        "SUPABASE_KEY debe contener una clave pública Publishable o una clave heredada anon."
    }
}

android {
    namespace = "ec.edu.uteq.noticias"
    compileSdk = 36
    buildToolsVersion = "36.0.0"

    defaultConfig {
        applicationId = "ec.edu.uteq.noticias"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1"
        buildConfigField("String", "SUPABASE_URL", "\"$projectUrl\"")
        buildConfigField("String", "SUPABASE_KEY", "\"$publicKey\"")
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation(platform("io.github.jan-tennert.supabase:bom:3.5.0"))
    implementation("io.github.jan-tennert.supabase:postgrest-kt")
    implementation("io.ktor:ktor-client-okhttp:3.4.2")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.10.0")
    implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.7.1")
}
