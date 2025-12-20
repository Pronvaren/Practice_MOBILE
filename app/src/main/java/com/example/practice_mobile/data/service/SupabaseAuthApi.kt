package com.example.practice_mobile.data.service


import com.example.practice_mobile.data.model.SignInRequest
import com.example.practice_mobile.data.model.SignInResponse
import com.example.practice_mobile.data.model.SignUpRequest
import com.example.practice_mobile.data.model.SignUpResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query

interface SupabaseAuthApi {

    // РЕГИСТРАЦИЯ, Щедрин Артем, 16.12.2025
    @Headers(
        "Content-Type: application/json",
        "apikey: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImVncnh1c21jaGJoZ3N5d2lvcHptIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTkyNjA3NzAsImV4cCI6MjA3NDgzNjc3MH0.Dp4Dw6USsvQetFkXxtIq5QwTUNmg504HerxB12QC6IQ"
    )
    @POST("auth/v1/signup")
    suspend fun signUp(
        @Body body: SignUpRequest
    ): Response<SignUpResponse>

    // АВТОРИЗАЦИЯ, Щедрин Артем, 16.12.2025
    @Headers(
        "Content-Type: application/json",
        "apikey: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImVncnh1c21jaGJoZ3N5d2lvcHptIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTkyNjA3NzAsImV4cCI6MjA3NDgzNjc3MH0.Dp4Dw6USsvQetFkXxtIq5QwTUNmg504HerxB12QC6IQ"
    )
    @POST("auth/v1/token?grant_type=password")
    suspend fun signIn(
        @Body body: SignInRequest
    ): Response<SignInResponse>
}