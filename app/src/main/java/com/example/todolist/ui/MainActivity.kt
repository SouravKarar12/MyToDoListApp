package com.example.todolist.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.todolist.R
import com.example.todolist.data.Task
import com.example.todolist.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

            private lateinit var binding: ActivityMainBinding

            override fun onCreate(savedInstanceState: Bundle?) {
                        super.onCreate(savedInstanceState)
                        binding = ActivityMainBinding.inflate(layoutInflater)
                        setContentView(binding.root)

                        // Load initial fragment, i.e., Load AuthFragment first
                        if (savedInstanceState == null) {
                                    supportFragmentManager.beginTransaction()
                                                .replace(R.id.fragmentContainer, AuthenticationFragment())
                                                .commit()
                        }
            }

            // Manual Navigation Method to AddEditFragment(Called from ListFragment)
            fun navigateToAddEdit(task: Task?) {
                        val fragment = AddEditFragment.newInstance(task)
                        supportFragmentManager.beginTransaction()
                                    .setCustomAnimations(
                                                android.R.anim.slide_in_left,
                                                android.R.anim.slide_out_right,
                                                android.R.anim.slide_in_left,
                                                android.R.anim.slide_out_right
                                    )
                                    .replace(R.id.fragmentContainer, fragment)
                                    .addToBackStack(null)
                                    .commit()
            }
}
