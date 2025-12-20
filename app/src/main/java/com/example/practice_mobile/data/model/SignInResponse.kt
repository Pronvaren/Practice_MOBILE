package com.example.practice_mobile.data.model

data class SignInResponse(
    val access_token: String,
    val refresh_token: String,
    val token_type: String,
    val expires_in: Int
)
