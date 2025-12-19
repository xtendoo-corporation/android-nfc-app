package com.nfcpulseras.app.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.nfcpulseras.app.NFCApp
import com.nfcpulseras.app.databinding.ActivityLoginBinding
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val prefsManager by lazy { NFCApp.instance.preferencesManager }
    private val repository by lazy { NFCApp.instance.repository }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Check if already logged in
        if (prefsManager.isLoggedIn()) {
            navigateToRoleActivity()
            return
        }

        setupListeners()
    }

    private fun setupListeners() {
        binding.loginButton.setOnClickListener {
            performLogin()
        }

        binding.registerButton.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun performLogin() {
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        showLoading(true)

        lifecycleScope.launch {
            try {
                val user = repository.login(email, password)

                if (user != null) {
                    prefsManager.saveUser(
                        userId = user.id,
                        email = user.email,
                        name = user.name,
                        role = user.role
                    )

                    navigateToRoleActivity()
                } else {
                    showError("Credenciales inválidas")
                }
            } catch (e: Exception) {
                showError("Error de conexión: ${e.message}")
                e.printStackTrace()
            } finally {
                showLoading(false)
            }
        }
    }

    private fun navigateToRoleActivity() {
        val role = prefsManager.userRole ?: return
        val intent = when (role) {
            "admin" -> Intent(this, AdminActivity::class.java)
            "taquilla" -> Intent(this, TaquillaActivity::class.java)
            "camarero" -> Intent(this, CamareroActivity::class.java)
            else -> {
                showError("Rol no reconocido")
                return
            }
        }
        startActivity(intent)
        finish()
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.loginButton.isEnabled = !show
        binding.registerButton.isEnabled = !show
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
