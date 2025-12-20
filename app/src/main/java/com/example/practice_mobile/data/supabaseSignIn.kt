package com.example.practice_mobile.data

import com.example.practice_mobile.data.model.SignInRequest
import com.example.practice_mobile.data.service.RetrofitClient

suspend fun supabaseSignIn(email: String, password: String): String {
    val response = RetrofitClient.supabaseApi.signIn(
        body = SignInRequest(email, password)
    )

    if (!response.isSuccessful || response.body() == null) {
        throw Exception(
            "Ошибка входа: ${response.errorBody()?.string()}"
        )
    }

    return response.body()!!.access_token
}