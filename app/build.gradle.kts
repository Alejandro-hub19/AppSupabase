plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.actividad01s7appmovil"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.actividad01s7appmovil"
        minSdk = 34
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // Proyecto Supabase PRACTICA-S7-APPMOVIL (clave publicable: solo lectura vía RLS)
        buildConfigField("String", "SUPABASE_URL", "\"https://uebozudeueaathrlzkcw.supabase.co\"")
        buildConfigField("String", "SUPABASE_KEY", "\"sb_publishable_ZKkjf23lCmqMVotqy_lH1A_WyuruFV-\"")
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation(libs.swiperefreshlayout)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.glide)
    // SDK de Supabase para Kotlin (módulo Postgrest) + motor HTTP de Ktor
    implementation(platform(libs.supabase.bom))
    implementation(libs.supabase.postgrest)
    implementation(libs.ktor.client.android)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}
