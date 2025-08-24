package com.example.parciali.data.repository

import com.example.parciali.data.api.RetrofitClient
import com.example.parciali.data.model.User

class UserRepository {
    private val apiService = RetrofitClient.apiService

    suspend fun getUsers(): List<User> {
        return apiService.getUsers()
    }

    suspend fun getUserById(id: Int): User {
        return apiService.getUserById(id)
    }
}