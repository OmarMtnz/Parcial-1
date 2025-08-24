package com.example.parciali.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parciali.data.model.User
import com.example.parciali.data.repository.UserRepository
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {
    private val repository = UserRepository()
    private val _user = MutableLiveData<User>()
    val user: LiveData<User> = _user

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchUserById(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val user = repository.getUserById(id)
                _user.value = user
                _error.value = ""
            } catch (e: Exception) {
                _error.value = "Error al cargar usuario: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}