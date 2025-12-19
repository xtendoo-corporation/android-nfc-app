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
import com.nfcpulseras.app.data.database.entities.BraceletEntity
import com.nfcpulseras.app.databinding.ActivityCamareroBinding
import com.nfcpulseras.app.utils.NFCHelper
import kotlinx.coroutines.launch
import java.util.Locale

class CamareroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCamareroBinding
    private val prefsManager by lazy { NFCApp.instance.preferencesManager }
    private val repository by lazy { NFCApp.instance.repository }
    private lateinit var nfcHelper: NFCHelper
    private var currentBracelet: BraceletEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCamareroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNFC()
        setupUI()
        setupListeners()
    }

    private fun setupNFC() {
        nfcHelper = NFCHelper(this)

        if (!nfcHelper.isNFCAvailable()) {
            binding.nfcStatusCard.visibility = View.VISIBLE
            binding.nfcStatusText.text = getString(R.string.nfc_not_available)
            binding.nfcScanButton.visibility = View.GONE
        } else if (!nfcHelper.isNFCEnabled()) {
            binding.nfcStatusCard.visibility = View.VISIBLE
            binding.nfcStatusText.text = getString(R.string.nfc_disabled)
            binding.nfcStatusCard.setOnClickListener {
                NFCHelper.showNFCSettings(this)
            }
        } else {
            binding.nfcStatusCard.visibility = View.VISIBLE
            binding.nfcStatusText.text = getString(R.string.nfc_ready)
        }

        nfcHelper.setOnTagDetectedListener { tagId ->
            runOnUiThread {
                binding.braceletIdEditText.setText(tagId)
                searchBracelet()
                Toast.makeText(this, "Pulsera detectada: $tagId", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupUI() {
        binding.toolbarTitle.text = "Hola, ${prefsManager.userName}"
    }

    private fun setupListeners() {
        binding.logoutButton.setOnClickListener {
            showLogoutDialog()
        }

        binding.searchButton.setOnClickListener {
            searchBracelet()
        }

        binding.nfcScanButton.setOnClickListener {
            Toast.makeText(this, "Acerca la pulsera NFC al dispositivo", Toast.LENGTH_SHORT).show()
        }

        binding.chargeButton.setOnClickListener {
            performCharge()
        }

        // Quick amount buttons
        binding.quick2Button.setOnClickListener { setQuickAmount(2.0) }
        binding.quick5Button.setOnClickListener { setQuickAmount(5.0) }
        binding.quick10Button.setOnClickListener { setQuickAmount(10.0) }
        binding.quick20Button.setOnClickListener { setQuickAmount(20.0) }
    }

    private fun setQuickAmount(amount: Double) {
        binding.amountEditText.setText(amount.toString())
    }

    private fun searchBracelet() {
        val braceletId = binding.braceletIdEditText.text.toString().trim().uppercase()

        if (braceletId.isEmpty()) {
            Toast.makeText(this, "Ingresa el ID de la pulsera", Toast.LENGTH_SHORT).show()
            return
        }

        showLoading(true)

        lifecycleScope.launch {
            try {
                val bracelet = repository.getBracelet(braceletId)

                if (bracelet != null) {
                    currentBracelet = bracelet
                    displayBraceletInfo(bracelet)
                } else {
                    showError("Pulsera no encontrada")
                    clearBraceletInfo()
                }
            } catch (e: Exception) {
                showError("Error: ${e.message}")
                clearBraceletInfo()
                e.printStackTrace()
            } finally {
                showLoading(false)
            }
        }
    }

    private fun displayBraceletInfo(bracelet: BraceletEntity) {
        binding.braceletInfoCard.visibility = View.VISIBLE
        binding.chargeCard.visibility = View.VISIBLE

        binding.braceletIdText.text = "Pulsera: ${bracelet.nfcId}"
        binding.clientNameText.text = "NFC ID: ${bracelet.nfcId}"
        binding.balanceText.text = String.format(Locale.getDefault(), "€%.2f", bracelet.balance)
    }

    private fun clearBraceletInfo() {
        binding.braceletInfoCard.visibility = View.GONE
        binding.chargeCard.visibility = View.GONE
        currentBracelet = null
    }

    private fun performCharge() {
        val bracelet = currentBracelet
        if (bracelet == null) {
            showError("Primero busca una pulsera")
            return
        }

        val amountStr = binding.amountEditText.text.toString()
        val amount = amountStr.toDoubleOrNull()

        if (amount == null || amount <= 0) {
            showError("Ingresa una cantidad válida")
            return
        }

        if (amount > bracelet.balance) {
            showError("Saldo insuficiente. Saldo actual: €${String.format(Locale.getDefault(), "%.2f", bracelet.balance)}")
            return
        }

        val userId = prefsManager.userId ?: run {
            showError("Usuario no autenticado")
            return
        }

        showLoading(true)

        lifecycleScope.launch {
            try {
                val result = repository.chargeBracelet(bracelet.nfcId, amount, userId)

                if (result.isSuccess) {
                    val updatedBracelet = result.getOrNull()!!
                    showSuccessDialog(amount, updatedBracelet.balance)

                    // Clear form
                    binding.amountEditText.text?.clear()
                    binding.descriptionEditText.text?.clear()
                    binding.braceletIdEditText.text?.clear()
                    clearBraceletInfo()
                } else {
                    showError(result.exceptionOrNull()?.message ?: "No se pudo realizar el cobro")
                }
            } catch (e: Exception) {
                showError("Error: ${e.message}")
                e.printStackTrace()
            } finally {
                showLoading(false)
            }
        }
    }

    private fun showSuccessDialog(amount: Double, newBalance: Double) {
        AlertDialog.Builder(this)
            .setTitle("✅ Cobro Exitoso")
            .setMessage(
                "Monto cobrado: €${String.format(Locale.getDefault(), "%.2f", amount)}\n" +
                "Saldo restante: €${String.format(Locale.getDefault(), "%.2f", newBalance)}"
            )
            .setPositiveButton("OK", null)
            .show()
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
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    override fun onResume() {
        super.onResume()
        if (nfcHelper.isNFCAvailable() && nfcHelper.isNFCEnabled()) {
            nfcHelper.enableForegroundDispatch()
        }
    }

    override fun onPause() {
        super.onPause()
        if (nfcHelper.isNFCAvailable()) {
            nfcHelper.disableForegroundDispatch()
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        nfcHelper.handleIntent(intent)
    }
}
