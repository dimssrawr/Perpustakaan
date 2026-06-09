package com.smartlibrary.ui.splash

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.smartlibrary.databinding.ActivitySplashBinding
import com.smartlibrary.ui.auth.LoginActivity
import com.smartlibrary.ui.user.MainActivity
import com.smartlibrary.ui.admin.AdminMainActivity

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Delay for 2 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            checkLoginSession()
        }, 2000)
    }

    private fun checkLoginSession() {
        val sharedPref = getSharedPreferences("smart_library_prefs", Context.MODE_PRIVATE)
        val isLoggedIn = sharedPref.getBoolean("is_logged_in", false)
        val role = sharedPref.getString("user_role", "")

        if (isLoggedIn) {
            if (role == "ADMIN") {
                startActivity(Intent(this, AdminMainActivity::class.java))
            } else {
                startActivity(Intent(this, MainActivity::class.java))
            }
        } else {
            startActivity(Intent(this, LoginActivity::class.java))
        }
        finish()
    }
}
