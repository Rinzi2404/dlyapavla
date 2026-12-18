plugins {
   id("com.android.library")
    //alias(libs.plugins.compose.compiler)
    id("org.jetbrains.kotlin.plugin.compose")
    id("maven-publish")
}

android {
    namespace = "com.example.uikit"
    compileSdk {
        version = release(37)

        buildFeatures {
            compose = true
        }
        publishing{
            singleVariant("release")
        }
    }


    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

dependencies {
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    implementation(platform("androidx.compose:compose-bom:2024.09.00")) // BOM для версий
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics") // <-- ИМЕННО ОНА ДАЁТ Color
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("io.coil-kt:coil-compose:2.6.0")
}
afterEvaluate {
    publishing{
        publications{
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.example.uikit"
                artifactId="uikit"
                version = "1.0.99"
            }
        }
    }

}