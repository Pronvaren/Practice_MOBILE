package com.example.practice_mobile.ui

import android.graphics.Bitmap
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ProfileViewModel : ViewModel() {
    var uiState by mutableStateOf(ProfileUiState())
        private set

    fun update(
        firstName: String = uiState.firstName,
        lastName: String = uiState.lastName,
        address: String = uiState.address,
        phone: String = uiState.phone,
        photo: Bitmap? = uiState.photo
    ) {
        uiState = uiState.copy(
            firstName = firstName,
            lastName = lastName,
            address = address,
            phone = phone,
            photo = photo
        )
    }
}
