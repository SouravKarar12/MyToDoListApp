package com.example.todolist.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.todolist.R
import com.example.todolist.databinding.FragmentAuthenticationBinding
import com.example.todolist.utils.SessionManager
import java.security.MessageDigest

class AuthenticationFragment : Fragment(R.layout.fragment_authentication) {

            private lateinit var binding: FragmentAuthenticationBinding
            private lateinit var sessionManager: SessionManager

            override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
                        super.onViewCreated(view, savedInstanceState)
                        binding = FragmentAuthenticationBinding.bind(view)
                        sessionManager = SessionManager(requireContext())

                        // Check if user is already registered
                        if (sessionManager.isRegistered()) {
                                    setupLoginMode()
                        } else {
                                    setupRegisterMode()
                        }
            }

            private fun setupRegisterMode() {
                        binding.tvWelcome.text = "Setup Profile"
                        binding.tvSubtitle.text = "Create a username and PIN"
                        binding.btnAuth.text = "Register & Login"
                        binding.tilUsername.visibility = View.VISIBLE

                        binding.btnAuth.setOnClickListener {
                                    val username = binding.etUsername.text.toString()
                                    val pin = binding.etPin.text.toString()

                                    if (username.isBlank() || pin.length != 4) {
                                                Toast.makeText(context, "Please enter a username and 4-digit PIN", Toast.LENGTH_SHORT).show()
                                                return@setOnClickListener
                                    }

                                    // Save Data
                                    val pinHash = hashPin(pin)
                                    sessionManager.saveUser(username, pinHash)

                                    // Navigate to App
                                    navigateToTodoList()
                        }
            }

            private fun setupLoginMode() {
                        val username = sessionManager.getUsername()
                        binding.tvWelcome.text = "Welcome back, $username"
                        binding.tvSubtitle.text = "Enter your 4-Digit PIN to continue"
                        binding.btnAuth.text = "Unlock"
                        binding.tilUsername.visibility = View.GONE // Hide username field

                        binding.btnAuth.setOnClickListener {
                                    val enteredPin = binding.etPin.text.toString()

                                    if (enteredPin.length != 4) {
                                                Toast.makeText(context, "Enter 4-digit PIN", Toast.LENGTH_SHORT).show()
                                                return@setOnClickListener
                                    }

                                    // Verify PIN
                                    val storedHash = sessionManager.getPinHash()
                                    val enteredHash = hashPin(enteredPin)

                                    if (storedHash == enteredHash) {
                                                navigateToTodoList()
                                    } else {
                                                binding.etPin.error = "Incorrect PIN"
                                                binding.etPin.setText("")
                                    }
                        }
            }

            private fun navigateToTodoList() {
                        // Swap AuthFragment with ListFragment
                        parentFragmentManager.beginTransaction()
                                    .setCustomAnimations(
                                                android.R.anim.slide_in_left,
                                                android.R.anim.slide_out_right,
                                                android.R.anim.slide_in_left,
                                                android.R.anim.slide_out_right)
                                    .replace(R.id.fragmentContainer, ListFragment())
                                    .commit()
            }

            // SHA-256 Hashing Function
            private fun hashPin(pin: String): String {
                        val bytes = pin.toByteArray()
                        val md = MessageDigest.getInstance("SHA-256")
                        val digest = md.digest(bytes)
                        return digest.joinToString("") { "%02x".format(it) }
                       // return digest.fold("") { str, it -> str + "%02x".format(it) }
            }
}
