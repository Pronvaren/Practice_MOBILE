package com.example.practice_mobile.ui

import android.graphics.Bitmap

data class ProfileUiState(
    val firstName: String = "",
    val lastName: String = "",
    val address: String = "",
    val phone: String = "",
    val photo: Bitmap? = null
)

