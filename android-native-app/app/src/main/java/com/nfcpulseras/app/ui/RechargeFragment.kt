package com.nfcpulseras.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.nfcpulseras.app.NFCApp
import com.nfcpulseras.app.data.database.entities.BraceletEntity
import com.nfcpulseras.app.databinding.FragmentRechargeBinding
import kotlinx.coroutines.launch
import java.util.Locale

class RechargeFragment : Fragment() {

    private var _binding: FragmentRechargeBinding? = null
    private val binding get() = _binding!!
    private val repository by lazy { NFCApp.instance.repository }
    private val prefsManager by lazy { NFCApp.instance.preferencesManager }
    private var currentBracelet: BraceletEntity? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRechargeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
    }

    private fun setupListeners() {
        binding.searchButton.setOnClickListener {
            searchBracelet()
        }

        binding.rechargeButton.setOnClickListener {
            performRecharge()
        }
    }

    private fun searchBracelet() {
        val braceletId = binding.braceletIdEditText.text.toString().trim().uppercase()

        if (braceletId.isEmpty()) {
            Toast.makeText(context, "Ingresa el ID de la pulsera", Toast.LENGTH_SHORT).show()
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
        binding.rechargeCard.visibility = View.VISIBLE

        binding.braceletIdText.text = "Pulsera: ${bracelet.nfcId}"
        binding.clientNameText.text = "NFC ID: ${bracelet.nfcId}"
        binding.balanceText.text = String.format(Locale.getDefault(), "€%.2f", bracelet.balance)
    }

    private fun clearBraceletInfo() {
        binding.braceletInfoCard.visibility = View.GONE
        binding.rechargeCard.visibility = View.GONE
        currentBracelet = null
    }

    private fun performRecharge() {
        val bracelet = currentBracelet
        if (bracelet == null) {
            showError("Primero busca una pulsera")
            return
        }

        val amountStr = binding.rechargeAmountEditText.text.toString()
        val amount = amountStr.toDoubleOrNull()

        if (amount == null || amount <= 0) {
            showError("Ingresa una cantidad válida")
            return
        }

        val userId = prefsManager.userId ?: run {
            showError("Usuario no autenticado")
            return
        }

        showLoading(true)

        lifecycleScope.launch {
            try {
                val result = repository.rechargeBracelet(bracelet.nfcId, amount, userId)

                if (result.isSuccess) {
                    val updatedBracelet = result.getOrNull()!!
                    showSuccessDialog(updatedBracelet.balance)

                    binding.rechargeAmountEditText.text?.clear()
                    binding.braceletIdEditText.text?.clear()
                    clearBraceletInfo()
                } else {
                    showError(result.exceptionOrNull()?.message ?: "No se pudo realizar la recarga")
                }
            } catch (e: Exception) {
                showError("Error: ${e.message}")
                e.printStackTrace()
            } finally {
                showLoading(false)
            }
        }
    }

    private fun showSuccessDialog(newBalance: Double) {
        AlertDialog.Builder(requireContext())
            .setTitle("✅ Recarga Exitosa")
            .setMessage("Nuevo saldo: €${String.format(Locale.getDefault(), "%.2f", newBalance)}")
            .setPositiveButton("OK", null)
            .show()
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
    }

    private fun showError(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

