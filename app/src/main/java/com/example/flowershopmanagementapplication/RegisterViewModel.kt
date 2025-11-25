package com.example.flowershopmanagementapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.math.BigInteger
import java.security.MessageDigest

class RegisterViewModel(private val repository: UserRepository) : ViewModel() {

    private val _registrationResult = MutableLiveData<RegistrationState>()
            val registrationResult: LiveData<RegistrationState> = _registrationResult

    sealed class RegistrationState {
        object Loading : RegistrationState()
        object Success : RegistrationState()
        data class Error(val message: String) : RegistrationState()
        object Initial : RegistrationState()
    }

    init {
        _registrationResult.value = RegistrationState.Initial
    }

    fun performRegistration(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String
    ) {
        _registrationResult.value = RegistrationState.Loading

        // Basic Input Validation
        if (fullName.isBlank() || email.isBlank() || phone.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            _registrationResult.value = RegistrationState.Error("All fields are required.")
            return
        }

        if (password != confirmPassword) {
            _registrationResult.value = RegistrationState.Error("Passwords do not match.")
            return
        }

        val passwordHash = md5(password)

        viewModelScope.launch {
            // 1. Check if the email already exists
            if (repository.getUserByEmail(email) != null) {
                _registrationResult.postValue(RegistrationState.Error("A user with this email already exists."))
                return@launch
            }

            // 2. Create the new User object (Defaulting to 'Client' userType)
            val newUser = User(
                fullName = fullName,
                phone_Number  = phone,
                emailAddress = email,
                passwordHash = passwordHash,
                userType = "Client" // Default user type for new registration
            )

            // 3. Register the user
            val newRowId = repository.registerUser(newUser)

            // 4. Update the UI state
            if (newRowId > 0) {
                _registrationResult.postValue(RegistrationState.Success)
            } else {
                _registrationResult.postValue(RegistrationState.Error("Registration failed. Please try again."))
            }
        }
    }

    // MD5 hashing function (must be consistent with the one used for LoginViewModel/DatabaseCallback)
    private fun md5(input: String): String {
        return try {
            val md = MessageDigest.getInstance("MD5")
            BigInteger(1, md.digest(input.toByteArray()))
                .toString(16)
                .padStart(32, '0')
        } catch (e: Exception) {
            ""
        }
    }
}

// ViewModel Factory for dependency injection
class RegisterViewModelFactory(private val repository: UserRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RegisterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RegisterViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}