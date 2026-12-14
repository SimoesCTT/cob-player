plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.cobplayer.app"
    compileSdk = 36

    signingConfigs {
        create("release") {
            // Signing credentials are never stored in this repository.
            // Supply them locally via environment variables
            // (COB_KEYSTORE, COB_STORE_PASSWORD, COB_KEY_ALIAS,
            // COB_KEY_PASSWORD) or Gradle properties in
            // ~/.gradle/gradle.properties (cobKeystore, cobStorePassword,
            // cobKeyAlias, cobKeyPassword), e.g.:
            //   COB_STORE_PASSWORD=... COB_KEY_PASSWORD=... ./gradlew assembleRelease
            // With none set (e.g. CI assembleDebug) the passwords default
            // to empty and only the debug build is expected to run.
            storeFile = file(
                System.getenv("COB_KEYSTORE")
                    ?: project.findProperty("cobKeystore") as String?
                    ?: "../cob-release.jks"
            )
            storePassword = System.getenv("COB_STORE_PASSWORD")
                ?: project.findProperty("cobStorePassword") as String?
                ?: ""
            keyAlias = System.getenv("COB_KEY_ALIAS")
                ?: project.findProperty("cobKeyAlias") as String?
                ?: "cob"
            keyPassword = System.getenv("COB_KEY_PASSWORD")
                ?: project.findProperty("cobKeyPassword") as String?
                ?: ""
        }
    }

    defaultConfig {
        applicationId = "com.cobplayer.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 4
        versionName = "1.1.2"
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    packaging {
        resources {
            excludes += "META-INF/versions/9/OSGI-INF/MANIFEST.MF"
            excludes += "META-INF/DEPENDENCIES"
            excludes += "META-INF/LICENSE*"
            excludes += "META-INF/NOTICE*"
            excludes += "META-INF/*.kotlin_module"
        }
    }

    lint {
        checkReleaseBuilds = false
        abortOnError = false
    }

    buildFeatures { viewBinding = true }
}

dependencies {
    val media3Version = "1.11.1"

    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.documentfile:documentfile:1.0.1")
    implementation("androidx.security:security-crypto:1.1.0-alpha06")

    // Media3 / ExoPlayer
    implementation("androidx.media3:media3-exoplayer:$media3Version")
    implementation("androidx.media3:media3-ui:$media3Version")
    implementation("androidx.media3:media3-session:$media3Version")
    implementation("androidx.media3:media3-common:$media3Version")
    implementation("io.github.anilbeesetti:nextlib-media3ext:1.11.1-0.16.0")
    implementation("androidx.media3:media3-cast:$media3Version")
    implementation("androidx.mediarouter:mediarouter:1.7.0")
    implementation("com.google.android.gms:play-services-cast-framework:21.5.0")
    implementation("androidx.documentfile:documentfile:1.0.1")
    implementation("com.hierynomus:smbj:0.13.0")
    implementation("commons-net:commons-net:3.10.0")
    implementation("androidx.media3:media3-cast:$media3Version")
    implementation("androidx.mediarouter:mediarouter:1.7.0")
    implementation("com.google.android.gms:play-services-cast-framework:21.5.0")

    // SMB2/SMB3 client for network shares

    // FTP / FTPS

    // JSch for SFTP
    implementation("com.github.mwiede:jsch:0.2.18")

    // FFmpeg extension — decodes AC3, DTS, ALAC, and more.
    // Requires native libs to be built via NDK. If your build fails
    // with "missing .so", comment this line out — the app still works
    // with device codecs.
    // implementation("androidx.media3:media3-exoplayer-ffmpeg:$media3Version")
}
