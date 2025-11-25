package com.example.flowershopmanagementapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider

class  RegisterActivity : AppCompatActivity() {

    private lateinit var viewModel: RegisterViewModel
    private lateinit var etFullName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // 1. Initialize Views by ID
        etFullName = findViewById(R.id.et_full_name)
        etEmail = findViewById(R.id.et_email)
        etPhone = findViewById(R.id.et_phone)
        etPassword = findViewById(R.id.et_password)
        etConfirmPassword = findViewById(R.id.et_confirm_password)
        btnRegister = findViewById(R.id.btn_register)
        progressBar = findViewById(R.id.progress_bar)

        // 2. Initialize ViewModel using Factory
        val userDao = AppDatabase.getDatabase(applicationContext).userDao()
        val repository = UserRepository(userDao)
        val factory = RegisterViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(RegisterViewModel::class.java)

        // 3. Observe Registration State
        viewModel.registrationResult.observe(this, Observer { state ->
            when (state) {
                is RegisterViewModel.RegistrationState.Loading -> {
                    progressBar.visibility = View.VISIBLE
                    btnRegister.isEnabled = false
                }

                is RegisterViewModel.RegistrationState.Success -> {
                    progressBar.visibility = View.GONE
                    btnRegister.isEnabled = true
                    Toast.makeText(
                        this,
                        "Registration successful! You can now log in.",
                        Toast.LENGTH_LONG
                    ).show()

                    // Navigate to the Login screen
                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }

                is RegisterViewModel.RegistrationState.Error -> {
                    progressBar.visibility = View.GONE
                    btnRegister.isEnabled = true
                    Toast.makeText(this, "Error: ${state.message}", Toast.LENGTH_LONG).show()
                }

                is RegisterViewModel.RegistrationState.Initial -> {
                    progressBar.visibility = View.GONE
                    btnRegister.isEnabled = true
                }
            }
        })

        // 4. Handle Register Button Click
        btnRegister.setOnClickListener {
            val fullName = etFullName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            viewModel.performRegistration(fullName, email, phone, password, confirmPassword)
        }
    }
}

