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
import com.nfcpulseras.app.databinding.FragmentNewBraceletBinding
import kotlinx.coroutines.launch
import java.util.Locale

class NewBraceletFragment : Fragment() {

    private var _binding: FragmentNewBraceletBinding? = null
    private val binding get() = _binding!!
    private val repository by lazy { NFCApp.instance.repository }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNewBraceletBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
    }

    private fun setupListeners() {
        binding.createButton.setOnClickListener {
            createBracelet()
        }
    }

    private fun createBracelet() {
        val braceletId = binding.braceletIdEditText.text.toString().trim().uppercase()
        val balanceStr = binding.initialBalanceEditText.text.toString()
        val balance = balanceStr.toDoubleOrNull() ?: 0.0

        if (braceletId.isEmpty()) {
            Toast.makeText(context, "Por favor ingresa el ID de la pulsera", Toast.LENGTH_SHORT).show()
            return
        }

        if (balance < 0) {
            Toast.makeText(context, "El saldo debe ser mayor o igual a 0", Toast.LENGTH_SHORT).show()
            return
        }

        showLoading(true)

        lifecycleScope.launch {
            try {
                val result = repository.createBracelet(braceletId, balance)

                if (result.isSuccess) {
                    showSuccessDialog(braceletId, balance)
                    clearForm()
                } else {
                    showError(result.exceptionOrNull()?.message ?: "No se pudo crear la pulsera")
                }
            } catch (e: Exception) {
                showError("Error: ${e.message}")
                e.printStackTrace()
            } finally {
                showLoading(false)
            }
        }
    }

    private fun showSuccessDialog(braceletId: String, balance: Double) {
        AlertDialog.Builder(requireContext())
            .setTitle("✅ Pulsera Creada")
            .setMessage("Pulsera $braceletId creada con saldo €${String.format(Locale.getDefault(), "%.2f", balance)}")
            .setPositiveButton("OK", null)
            .show()
    }

    private fun clearForm() {
        binding.braceletIdEditText.text?.clear()
        binding.clientNameEditText.text?.clear()
        binding.initialBalanceEditText.text?.clear()
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.createButton.isEnabled = !show
    }

    private fun showError(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

