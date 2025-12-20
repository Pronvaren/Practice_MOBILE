package com.example.practice_mobile.data

import com.example.practice_mobile.data.model.SignUpRequest
import com.example.practice_mobile.data.service.RetrofitClient

suspend fun supabaseSignUp(email: String, password: String) {
    val response = RetrofitClient.supabaseApi.signUp(
        SignUpRequest(email, password)
    )

    if (!response.isSuccessful) {
        throw Exception(
            "Ошибка ${response.code()}: ${response.errorBody()?.string()}"
        )
    }
}