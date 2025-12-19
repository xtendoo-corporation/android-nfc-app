package com.nfcpulseras.app.utils

import android.app.Activity
import android.app.PendingIntent
import android.content.Intent
import android.content.IntentFilter
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.nfc.tech.*
import android.os.Build
import android.widget.Toast
import java.io.IOException

class NFCHelper(private val activity: Activity) {

    private var nfcAdapter: NfcAdapter? = null
    private var onTagDetectedListener: ((String) -> Unit)? = null

    init {
        nfcAdapter = NfcAdapter.getDefaultAdapter(activity)
    }

    fun isNFCAvailable(): Boolean {
        return nfcAdapter != null
    }

    fun isNFCEnabled(): Boolean {
        return nfcAdapter?.isEnabled == true
    }

    fun setOnTagDetectedListener(listener: (String) -> Unit) {
        onTagDetectedListener = listener
    }

    fun enableForegroundDispatch() {
        if (nfcAdapter == null) return

        val intent = Intent(activity, activity.javaClass).apply {
            addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
        }

        val pendingIntent = PendingIntent.getActivity(
            activity,
            0,
            intent,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                PendingIntent.FLAG_MUTABLE
            } else {
                0
            }
        )

        val intentFilters = arrayOf(
            IntentFilter(NfcAdapter.ACTION_TAG_DISCOVERED),
            IntentFilter(NfcAdapter.ACTION_TECH_DISCOVERED),
            IntentFilter(NfcAdapter.ACTION_NDEF_DISCOVERED)
        )

        val techList = arrayOf(
            arrayOf(NfcA::class.java.name),
            arrayOf(NfcB::class.java.name),
            arrayOf(NfcF::class.java.name),
            arrayOf(NfcV::class.java.name),
            arrayOf(Ndef::class.java.name),
            arrayOf(NdefFormatable::class.java.name),
            arrayOf(MifareClassic::class.java.name),
            arrayOf(MifareUltralight::class.java.name)
        )

        nfcAdapter?.enableForegroundDispatch(activity, pendingIntent, intentFilters, techList)
    }

    fun disableForegroundDispatch() {
        nfcAdapter?.disableForegroundDispatch(activity)
    }

    fun handleIntent(intent: Intent?) {
        if (intent == null) return

        val action = intent.action
        if (action == NfcAdapter.ACTION_TAG_DISCOVERED ||
            action == NfcAdapter.ACTION_TECH_DISCOVERED ||
            action == NfcAdapter.ACTION_NDEF_DISCOVERED
        ) {
            val tag: Tag? = intent.getParcelableExtra(NfcAdapter.EXTRA_TAG)
            tag?.let {
                val tagId = readTagId(it)
                onTagDetectedListener?.invoke(tagId)
            }
        }
    }

    private fun readTagId(tag: Tag): String {
        // Convertir el ID del tag a string hexadecimal
        val id = tag.id
        return bytesToHex(id)
    }

    private fun bytesToHex(bytes: ByteArray): String {
        val hexArray = "0123456789ABCDEF"
        val hexChars = CharArray(bytes.size * 2)
        for (i in bytes.indices) {
            val v = bytes[i].toInt() and 0xFF
            hexChars[i * 2] = hexArray[v ushr 4]
            hexChars[i * 2 + 1] = hexArray[v and 0x0F]
        }
        return String(hexChars)
    }

    fun readNdefMessage(tag: Tag): String? {
        val ndef = Ndef.get(tag) ?: return null

        try {
            ndef.connect()
            val ndefMessage = ndef.ndefMessage
            if (ndefMessage != null && ndefMessage.records.isNotEmpty()) {
                val payload = ndefMessage.records[0].payload
                // El primer byte en registros de texto es el código de idioma
                val textEncoding = if ((payload[0].toInt() and 128) == 0) "UTF-8" else "UTF-16"
                val languageCodeLength = payload[0].toInt() and 51

                return String(
                    payload,
                    languageCodeLength + 1,
                    payload.size - languageCodeLength - 1,
                    charset(textEncoding)
                )
            }
        } catch (e: IOException) {
            e.printStackTrace()
        } finally {
            try {
                ndef.close()
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }

        return null
    }

    companion object {
        fun showNFCSettings(activity: Activity) {
            Toast.makeText(
                activity,
                "Por favor activa NFC en la configuración",
                Toast.LENGTH_LONG
            ).show()

            try {
                activity.startActivity(Intent(android.provider.Settings.ACTION_NFC_SETTINGS))
            } catch (e: Exception) {
                activity.startActivity(Intent(android.provider.Settings.ACTION_WIRELESS_SETTINGS))
            }
        }
    }
}

