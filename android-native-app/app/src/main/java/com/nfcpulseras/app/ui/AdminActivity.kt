package com.nfcpulseras.app.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.nfcpulseras.app.NFCApp
import com.nfcpulseras.app.R
import com.nfcpulseras.app.databinding.ActivityAdminBinding
import kotlinx.coroutines.launch
import java.util.Locale

class AdminActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminBinding
    private val prefsManager by lazy { NFCApp.instance.preferencesManager }
    private val repository by lazy { NFCApp.instance.repository }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setupListeners()
        loadStats()

        val createUserButton = findViewById<com.google.android.material.button.MaterialButton>(R.id.createUserButton)
        createUserButton.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun setupUI() {
        binding.toolbarTitle.text = "Hola, ${prefsManager.userName}"
    }

    private fun setupListeners() {
        binding.logoutButton.setOnClickListener {
            showLogoutDialog()
        }

        binding.refreshButton.setOnClickListener {
            loadStats()
        }
    }

    private fun loadStats() {
        showLoading(true)

        lifecycleScope.launch {
            try {
                val stats = repository.getStatistics()
                displayStats(stats)
            } catch (e: Exception) {
                showError("Error al cargar estadísticas: ${e.message}")
                e.printStackTrace()
            } finally {
                showLoading(false)
            }
        }
    }

    private fun displayStats(stats: com.nfcpulseras.app.data.repository.Statistics) {
        binding.totalBraceletsText.text = stats.totalBracelets.toString()
        binding.activeBraceletsText.text = stats.activeBracelets.toString()
        binding.totalBalanceText.text = String.format(Locale.getDefault(), "€%.2f", stats.totalBalance)
        binding.transactionsTodayText.text = stats.transactionsToday.toString()
        binding.depositsTodayText.text = String.format(Locale.getDefault(), "€%.0f", stats.depositsToday)
        binding.chargesTodayText.text = String.format(Locale.getDefault(), "€%.0f", stats.chargesToday)
    }

    private fun showLogoutDialog() {
        AlertDialog.Builder(this)
            .setTitle("Cerrar Sesión")
            .setMessage("¿Estás seguro que deseas salir?")
            .setPositiveButton("Salir") { _, _ ->
                prefsManager.clearAll()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.refreshButton.isEnabled = !show
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
