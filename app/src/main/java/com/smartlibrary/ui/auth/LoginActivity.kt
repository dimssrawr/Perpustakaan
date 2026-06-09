package com.smartlibrary.ui.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.databinding.ActivityLoginBinding
import com.smartlibrary.ui.admin.AdminMainActivity
import com.smartlibrary.ui.user.MainActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var repository: LibraryRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Room DB & Repository
        val database = AppDatabase.getDatabase(this, lifecycleScope)
        repository = LibraryRepository(database.userDao(), database.bookDao(), database.loanDao())

        binding.btnLogin.setOnClickListener {
            performLogin()
        }

        binding.tvRegisterLink.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun performLogin() {
        val username = binding.etUsername.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            val user = repository.getUserByUsername(username)
            if (user != null && user.password == password) {
                // Save session in SharedPreferences
                val sharedPref = getSharedPreferences("smart_library_prefs", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    putBoolean("is_logged_in", true)
                    putInt("user_id", user.id)
                    putString("username", user.username)
                    putString("user_fullname", user.fullName)
                    putString("user_email", user.email)
                    putString("user_role", user.role)
                    apply()
                }

                Toast.makeText(this@LoginActivity, "Login berhasil!", Toast.LENGTH_SHORT).show()

                // Route based on role
                val intent = if (user.role == "ADMIN") {
                    Intent(this@LoginActivity, AdminMainActivity::class.java)
                } else {
                    Intent(this@LoginActivity, MainActivity::class.java)
                }
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this@LoginActivity, "Username atau password salah!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
