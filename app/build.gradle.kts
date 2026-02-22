plugins {
            alias(libs.plugins.android.application)
            alias(libs.plugins.kotlin.android)
            id("kotlin-parcelize")
            id("kotlin-kapt")
}

android {
            namespace = "com.example.todolist"
            compileSdk {
                        version = release(36)
            }

            defaultConfig {
                        applicationId = "com.example.todolist"
                        minSdk = 24
                        targetSdk = 36
                        versionCode = 1
                        versionName = "1.0"

                        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
            kotlinOptions {
                        jvmTarget = "11"
            }
            buildFeatures {
                        viewBinding = true
            }
}

dependencies {
            implementation(libs.androidx.core.ktx)
            implementation(libs.androidx.appcompat)
            implementation(libs.material)
            implementation(libs.androidx.activity)
            implementation(libs.androidx.constraintlayout)
            testImplementation(libs.junit)
            androidTestImplementation(libs.androidx.junit)
            androidTestImplementation(libs.androidx.espresso.core)

            implementation ("com.github.bumptech.glide:glide:4.15.1")
            implementation("androidx.recyclerview:recyclerview:1.3.2")
            implementation("androidx.cardview:cardview:1.0.0")
            implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.6.4")
            implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.4")
            implementation ("androidx.lifecycle:lifecycle-viewmodel-ktx:2.5.1")
            implementation ("androidx.lifecycle:lifecycle-livedata-ktx:2.5.1")
            implementation ("com.google.code.gson:gson:2.9.1")
            implementation(libs.androidx.room.runtime)
            implementation(libs.androidx.room.ktx)
            kapt(libs.androidx.room.compiler)
            implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
            implementation("androidx.fragment:fragment-ktx:1.6.2")
}
