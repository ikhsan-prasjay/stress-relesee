package com.example.stressrelease

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.stressrelease.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding supaya lebih aman dari NullPointer
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val name = binding.etName.text?.toString()?.trim() ?: ""
            val email = binding.etEmail.text?.toString()?.trim() ?: ""
            val phone = binding.etPhone.text?.toString()?.trim() ?: ""

            if (validateInput(name, email, phone)) {
                Toast.makeText(this, "Login berhasil untuk: $name", Toast.LENGTH_SHORT).show()

                // Contoh pindah ke MainActivity
                // startActivity(Intent(this, MainActivity::class.java))
                // finish()
            }
        }
    }

    private fun validateInput(name: String, email: String, phone: String): Boolean {
        if (name.isEmpty()) {
            binding.etName.error = "Nama wajib diisi"
            return false
        }
        if (email.isEmpty()) {
            binding.etEmail.error = "Email wajib diisi"
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = "Format email tidak valid"
            return false
        }
        if (phone.isEmpty()) {
            binding.etPhone.error = "Nomor telepon wajib diisi"
            return false
        }
        if (!Patterns.PHONE.matcher(phone).matches()) {
            binding.etPhone.error = "Format nomor telepon tidak valid"
            return false
        }
        return true
    }
}
