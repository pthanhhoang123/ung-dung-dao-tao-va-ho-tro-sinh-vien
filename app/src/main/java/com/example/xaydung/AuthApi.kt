package com.example.xaydung

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

data class LoginRequest(val studentId: String, val password: String)
data class LoginResponse(val token: String, val studentName: String)

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}

object ApiClient {
    // 10.0.2.2 là máy tính của bạn khi nhìn từ máy ảo Android
    val auth: AuthApi = Retrofit.Builder()
        .baseUrl("http://localhost:3000/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(AuthApi::class.java)
}
