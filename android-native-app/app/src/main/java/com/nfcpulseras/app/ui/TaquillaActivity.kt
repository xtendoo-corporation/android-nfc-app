package com.nfcpulseras.app.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.nfcpulseras.app.NFCApp
import com.nfcpulseras.app.databinding.ActivityTaquillaBinding

class TaquillaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTaquillaBinding
    private val prefsManager by lazy { NFCApp.instance.preferencesManager }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaquillaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setupListeners()
        setupViewPager()
    }

    private fun setupUI() {
        binding.toolbarTitle.text = "Hola, ${prefsManager.userName}"
    }

    private fun setupListeners() {
        binding.logoutButton.setOnClickListener {
            showLogoutDialog()
        }
    }

    private fun setupViewPager() {
        val adapter = TaquillaViewPagerAdapter(this)
        binding.viewPager.adapter = adapter

        // Conectar TabLayout con ViewPager2
        com.google.android.material.tabs.TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Nueva Pulsera"
                1 -> "Recargar"
                else -> ""
            }
        }.attach()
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
}

// ViewPager Adapter
class TaquillaViewPagerAdapter(activity: AppCompatActivity) : androidx.viewpager2.adapter.FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): androidx.fragment.app.Fragment {
        return when (position) {
            0 -> NewBraceletFragment()
            1 -> RechargeFragment()
            else -> NewBraceletFragment()
        }
    }
}
