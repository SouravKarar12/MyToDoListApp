package com.example.todolist.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.todolist.R
import com.example.todolist.data.model.OnboardingItem
import com.example.todolist.databinding.ActivityOnboardingBinding
import com.example.todolist.utils.SessionManager
import com.google.android.material.tabs.TabLayoutMediator

class OnboardingActivity : AppCompatActivity() {

            private lateinit var binding: ActivityOnboardingBinding
            private lateinit var sessionManager: SessionManager

            override fun onCreate(savedInstanceState: Bundle?) {
                        super.onCreate(savedInstanceState)
                        binding = ActivityOnboardingBinding.inflate(layoutInflater)
                        setContentView(binding.root)

                        sessionManager = SessionManager(this)

                        setupOnboardingItems()
                        setupClickListeners()
            }

            private fun setupOnboardingItems() {
                        val onboardingItems = listOf(

                                    OnboardingItem(
                                                title = "Organize Your Tasks",
                                                description = "Create tasks easily and keep your daily goals structured in one place.",
                                                imageRes = R.drawable.organize_tasks
                                    ),

                                    OnboardingItem(
                                                title = "Plan with Deadlines",
                                                description = "Set due dates and track outcomes by marking tasks as completed or failed.",
                                                imageRes = R.drawable.plan_deadlines
                                    ),

                                    OnboardingItem(
                                                title = "Find & Manage Fast",
                                                description = "Search, update or delete tasks quickly to keep your list clean and organized.",
                                                imageRes = R.drawable.find_manage
                                    ),

                                    OnboardingItem(
                                                title = "Secure & Offline",
                                                description = "Protect your tasks with PIN security and access them anytime, even without internet.",
                                                imageRes = R.drawable.secure_offline
                                    )
                        )

                        val adapter = OnboardingAdapter(onboardingItems)
                        binding.viewPager.adapter = adapter

                        // Connect TabLayout with ViewPager
                        TabLayoutMediator(binding.tabLayout, binding.viewPager) { _, _ -> }.attach()

                        // Apply custom dot animations
                        for (i in 0 until binding.tabLayout.tabCount) {
                                    val tab = binding.tabLayout.getTabAt(i)
                                    tab?.setCustomView(R.layout.tab_dot)
                        }

                        // Change Button Text on last page
                        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                                    override fun onPageSelected(position: Int) {
                                                super.onPageSelected(position)
                                                if (position == onboardingItems.size - 1) {
                                                            binding.btnNext.text = "GET STARTED"
                                                } else {
                                                            binding.btnNext.text = "NEXT"
                                                }
                                    }
                        })
            }

            private fun setupClickListeners() {
                        binding.btnNext.setOnClickListener {
                                    if (binding.viewPager.currentItem + 1 < (binding.viewPager.adapter?.itemCount ?: 0)) {
                                                binding.viewPager.currentItem += 1
                                    } else {
                                                finishOnboarding()
                                    }
                        }
            }

            private fun finishOnboarding() {
                        // Mark onboarding as done so it doesn't show again
                        sessionManager.setFirstRunCompleted()

                        // Go to Main Activity
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
            }
}
