package com.example.todolist.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
            private val prefs: SharedPreferences = context.getSharedPreferences("todo_app_prefs", Context.MODE_PRIVATE)
            private val editor: SharedPreferences.Editor = prefs.edit()

            companion object {
                        private const val KEY_IS_FIRST_RUN = "is_first_run"
                        private const val KEY_USERNAME = "username"
                        private const val KEY_PIN_HASH = "pin_hash"
            }

            // Onboarding Logic
            fun isFirstRun(): Boolean {
                        // Default is true (it is the first run)
                        return prefs.getBoolean(KEY_IS_FIRST_RUN, true)
            }

            fun setFirstRunCompleted() {
                        editor.putBoolean(KEY_IS_FIRST_RUN, false)
                        editor.apply()
            }

            // Authentication Logic
            fun isRegistered(): Boolean {
                        return prefs.contains(KEY_PIN_HASH)
            }

            fun saveUser(username: String, pinHash: String) {
                        editor.putString(KEY_USERNAME, username)
                        editor.putString(KEY_PIN_HASH, pinHash)
                        editor.apply()
            }

            fun getPinHash(): String? {
                        return prefs.getString(KEY_PIN_HASH, null)
            }

            fun getUsername(): String? {
                        return prefs.getString(KEY_USERNAME, "User")
            }
}
