package com.example.myapplication.data.remote

import com.example.myapplication.data.model.UserResponse
import retrofit2.Response

class UserRepository {

    suspend fun fetchUserProfile(): Response<UserResponse> {
        return RetrofitClient.api.getUserProfile()
    }
}