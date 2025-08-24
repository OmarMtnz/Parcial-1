package com.example.parciali.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parciali.data.model.User
import com.example.parciali.data.repository.UserRepository
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repository = UserRepository()
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchUsers() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val usersList = repository.getUsers()
                _users.value = usersList
                _error.value = ""
            } catch (e: Exception) {
                _error.value = "Error al cargar usuarios: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun filterUsers(query: String): List<User> {
        val currentUsers = _users.value ?: return emptyList()
        return if (query.isEmpty()) {
            currentUsers
        } else {
            currentUsers.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.address.city.contains(query, ignoreCase = true)
            }
        }
    }
}