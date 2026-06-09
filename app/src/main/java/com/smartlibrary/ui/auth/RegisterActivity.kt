package com.smartlibrary.ui.auth

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.model.User
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.databinding.ActivityRegisterBinding
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var repository: LibraryRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize Room DB & Repository
        val database = AppDatabase.getDatabase(this, lifecycleScope)
        repository = LibraryRepository(database.userDao(), database.bookDao(), database.loanDao())

        binding.btnRegister.setOnClickListener {
            performRegistration()
        }

        binding.tvLoginLink.setOnClickListener {
            finish()
        }
    }

    private fun performRegistration() {
        val fullName = binding.etFullname.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val username = binding.etUsername.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (fullName.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            // Check if username already exists
            val existingUser = repository.getUserByUsername(username)
            if (existingUser != null) {
                Toast.makeText(this@RegisterActivity, "Username sudah terdaftar!", Toast.LENGTH_SHORT).show()
                return@launch
            }

            // Create new User entity
            val newUser = User(
                username = username,
                password = password,
                email = email,
                fullName = fullName,
                role = "USER"
            )

            val result = repository.registerUser(newUser)
            if (result > 0) {
                Toast.makeText(this@RegisterActivity, "Registrasi berhasil! Silakan login.", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this@RegisterActivity, "Registrasi gagal, coba lagi.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
