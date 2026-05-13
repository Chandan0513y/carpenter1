package com.example.carpenter

import android.content.Context
import android.content.SharedPreferences

class FavoriteManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("favorites_prefs", Context.MODE_PRIVATE)

    fun isFavorite(itemId: String): Boolean {
        return prefs.getBoolean(itemId, false)
    }

    fun toggleFavorite(itemId: String): Boolean {
        val newState = !isFavorite(itemId)
        prefs.edit().putBoolean(itemId, newState).apply()
        return newState
    }
}