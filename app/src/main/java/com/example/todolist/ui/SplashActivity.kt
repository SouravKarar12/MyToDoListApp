package com.example.todolist.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AlphaAnimation
import androidx.appcompat.app.AppCompatActivity
import com.example.todolist.databinding.ActivitySplashBinding
import com.example.todolist.utils.SessionManager

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

            private lateinit var binding: ActivitySplashBinding
            private lateinit var sessionManager: SessionManager

            override fun onCreate(savedInstanceState: Bundle?) {
                        super.onCreate(savedInstanceState)

                        binding = ActivitySplashBinding.inflate(layoutInflater)
                        setContentView(binding.root)

                        sessionManager = SessionManager(this)

                        // 1. Setup Animation (Fade in the logo)
                        val fadeIn = AlphaAnimation(0f, 1f)
                        fadeIn.duration = 1000      // Animation takes 1 second
                        binding.ivLogo.startAnimation(fadeIn)

                        // 4. Setup Delay
                        Handler(Looper.getMainLooper()).postDelayed({

                                    // LOGIC CHANGE: Check where to go
                                    val intent = if (sessionManager.isFirstRun()) {
                                                Intent(this, OnboardingActivity::class.java)          // First time only, appears once after installation
                                    } else {
                                                Intent(this, MainActivity::class.java)              // Opens AuthenticationFragment automatically
                                    }

                                    startActivity(intent)

                                    finish()          // Close this activity so the user can't go back to it
                        }, 1000)
            }
}
