package com.example.flowershopmanagementapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: UserRepository) : ViewModel() {

    // LiveData to observe login status in the activity
    private val _loginResult = MutableLiveData<LoginState>()
    val loginResult: LiveData<LoginState> = _loginResult

    sealed class LoginState {
        object Loading : LoginState()
        data class Success(val user: User) : LoginState()
        object Error : LoginState()
        object Initial : LoginState()
    }
    init {
        _loginResult.value = LoginState.Initial
    }

    // Function triggered by the Login button in the View
    fun performLogin(email: String, password: String) {
        _loginResult.value = LoginState.Loading
        val passwordHash = md5(password)

        viewModelScope.launch {
            val user = repository.login(email, passwordHash)
            if (user != null) {
                _loginResult.value = LoginState.Success(user)
            } else {
                _loginResult.value = LoginState.Error
            }
        }
    }

    private fun md5(input: String): String {
        return input
    }
}