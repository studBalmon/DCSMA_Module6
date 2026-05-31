package com.example.a2laureats.data.local

import android.content.Context

class TokenStorage(context: Context) {
    private val prefs = context.getSharedPreferences("nobel_auth", Context.MODE_PRIVATE)

    fun getToken(): String? = prefs.getString("jwt_token", null)

    fun setToken(token: String) {
        prefs.edit().putString("jwt_token", token).apply()
    }

    fun clear() {
        prefs.edit().clear().apply()
    }

    fun hasToken(): Boolean = getToken() != null
}
