package com.nfcpulseras.app.ui

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.nfcpulseras.app.NFCApp
import com.nfcpulseras.app.R
import com.nfcpulseras.app.databinding.ActivityRegisterBinding
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val repository by lazy { NFCApp.instance.repository }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefsManager = NFCApp.instance.preferencesManager
        if (prefsManager.userRole != "admin") {
            Toast.makeText(this, "Solo el administrador puede crear cuentas nuevas", Toast.LENGTH_LONG).show()
            finish()
            return
        }
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRoleSpinner()
        setupListeners()
    }

    private fun setupRoleSpinner() {
        val roles = arrayOf("admin", "taquilla", "camarero")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, roles)
        binding.roleSpinner.setAdapter(adapter)
        binding.roleSpinner.setText(roles[2], false) // Default to camarero
        binding.roleSpinner.setOnClickListener {
            binding.roleSpinner.showDropDown()
        }
    }

    private fun setupListeners() {
        binding.registerButton.setOnClickListener {
            performRegister()
        }

        binding.loginButton.setOnClickListener {
            finish()
        }
    }

    private fun performRegister() {
        val name = binding.nameEditText.text.toString().trim()
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString()
        val role = binding.roleSpinner.text.toString()

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || role.isEmpty()) {
            Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        showLoading(true)

        lifecycleScope.launch {
            try {
                val result = repository.register(email, password, name, role)

                if (result.isSuccess) {
                    Toast.makeText(this@RegisterActivity, "Cuenta creada exitosamente", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    showError(result.exceptionOrNull()?.message ?: "Error al crear cuenta")
                }
            } catch (e: Exception) {
                showError("Error: ${e.message}")
                e.printStackTrace()
            } finally {
                showLoading(false)
            }
        }
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.registerButton.isEnabled = !show
        binding.loginButton.isEnabled = !show
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
