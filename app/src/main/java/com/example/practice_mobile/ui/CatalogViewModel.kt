package com.example.practice_mobile.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

data class Product(
    val id: Int,
    val name: String,
    val price: String,
    val imageRes: Int
)

class CatalogViewModel : ViewModel() {
    val favorites = mutableStateListOf<Product>()

    fun toggleFavorite(product: Product) {
        if (favorites.contains(product)) {
            favorites.remove(product)
        } else {
            favorites.add(product)
        }
    }
}
