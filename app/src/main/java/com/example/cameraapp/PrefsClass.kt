package com.example.cameraapp

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class PrefsClass(context : Context) {
    private val prefs : SharedPreferences = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    companion object{
        private val KEY_USERNAME = "username"
        private val KEY_IS_LOGGED_IN = "is_logged_in"
        private val KEY_THEME = "theme_mode"
    }

    fun setLoggedIn(isLoggedIn : Boolean){
        prefs.edit { putBoolean(KEY_IS_LOGGED_IN, isLoggedIn) }
    }

    fun isLoggedIn() = prefs.getBoolean(KEY_IS_LOGGED_IN,false)

    fun setUserName(userName : String){
        prefs.edit { putString(KEY_USERNAME, userName) }
    }

    fun getUserName() = prefs.getString(KEY_USERNAME,"") ?: ""

    fun setThemeMode(isDarkMode: Boolean) {
        prefs.edit { putString(KEY_THEME, if (isDarkMode) "dark" else "light") }
    }
    fun isDarkMode(): Boolean = prefs.getString(KEY_THEME, "light") == "dark"
    // Clear all data (for logout)
    fun clear() {
        prefs.edit { clear() }
    }
}
