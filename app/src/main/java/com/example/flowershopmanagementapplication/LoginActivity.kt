package com.example.flowershopmanagementapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

import com.example.flowershopmanagementapplication.viewmodel.LoginViewModelFactory

class LoginActivity : AppCompatActivity() {

    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Initialize dependencies
        val userDao = AppDatabase.getDatabase(applicationContext).userDao()
        val repository = UserRepository(userDao)
        // Note: You must provide the correct LoginViewModelFactory and ViewModel in your project
        viewModel = ViewModelProvider(this, LoginViewModelFactory(repository))[LoginViewModel::class.java]

        val emailEditText = findViewById<EditText>(R.id.et_email)
        val passwordEditText = findViewById<EditText>(R.id.et_password)
        val loginButton = findViewById<Button>(R.id.btn_login)

        // Observe the login result from the ViewModel (View observes ViewModel)
        // Using `observe` on the ViewModel's LiveData/StateFlow is correct.
        viewModel.loginResult.observe(this) { state ->
            when (state) {
                is LoginViewModel.LoginState.Loading -> {

                    // You need a layout for the LoginActivity that includes a progress bar.
                }

                is LoginViewModel.LoginState.Success -> {

                    val user = state.user
                    UserSessionManager.login(user)
                    Toast.makeText(this, "Welcome, ${state.user.fullName}!", Toast.LENGTH_LONG)
                        .show()

                    // Navigate to the main/dashboard activity (MainActivity acts as the router)
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }

                is LoginViewModel.LoginState.Error -> {

                    Toast.makeText(this, "Invalid credentials. Try again.", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }

        // Handle Login button click
        loginButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()
            viewModel.performLogin(email, password) // Delegate logic to ViewModel
        }
    }
}


