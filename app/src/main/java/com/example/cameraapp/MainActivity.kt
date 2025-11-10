package com.example.cameraapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private lateinit var prefs: PrefsClass

    @SuppressLint("UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = PrefsClass(this)

        setContentView(R.layout.activity_main)

        val usernameEdit = findViewById<EditText>(R.id.etUsername)
        val themeSwitch = findViewById<Switch>(R.id.switchTheme)
        val loginBtn = findViewById<Button>(R.id.btnLogin)
        val logoutBtn = findViewById<Button>(R.id.btnLogout)

        // Restore saved data
        usernameEdit.setText(prefs.getUserName())
        themeSwitch.isChecked = prefs.isDarkMode()

        // Apply saved theme (just a simulation)
        if (prefs.isDarkMode()) {
            Toast.makeText(this, "Dark Mode Active", Toast.LENGTH_SHORT).show()
        }

        // Handle theme toggle
        themeSwitch.setOnCheckedChangeListener { _, isChecked ->
            prefs.setThemeMode(isChecked)
            Toast.makeText(this, "Theme saved: ${if (isChecked) "Dark" else "Light"}", Toast.LENGTH_SHORT).show()
        }

        // Login
        loginBtn.setOnClickListener {
            val name = usernameEdit.text.toString()
            if (name.isNotEmpty()) {
                prefs.setUserName(name)
                prefs.setLoggedIn(true)
                Toast.makeText(this, "Welcome, $name!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Enter username first", Toast.LENGTH_SHORT).show()
            }
        }

        // Logout
        logoutBtn.setOnClickListener {
            prefs.clear()
            Toast.makeText(this, "Logged out & preferences cleared", Toast.LENGTH_SHORT).show()
        }
    }
}
