package com.example.carpenter

data class DesignItem(
    val name: String,
    val material: String,
    val price: String,
    val image: Int,
    val woodNeeded: String,
    var isFavorite: Boolean = false // Added for Success Criteria
)