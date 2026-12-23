package com.example.secretmessage

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.secretmessage.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    private val MASTER_KEY = "berisatuperzan"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences("secret_prefs", MODE_PRIVATE)

        // Precargamos los valores ya guardados para que no tenga que reescribir todo si solo cambio uno
        binding.etNuevaClave.setText(prefs.getString("clave", ""))
        binding.etMensaje.setText(prefs.getString("mensaje", ""))
        binding.etMensajePremio.setText(prefs.getString("mensaje_premio", ""))

        binding.etClaveMaestra.setOnEditorActionListener { _, _, _ ->
            if (binding.etClaveMaestra.text.toString() == MASTER_KEY) {
                binding.etNuevaClave.visibility = View.VISIBLE
                binding.etMensaje.visibility = View.VISIBLE
                binding.etMensajePremio.visibility = View.VISIBLE
                binding.btnGuardar.visibility = View.VISIBLE
            } else {
                Toast.makeText(this, "Clave maestra incorrecta", Toast.LENGTH_SHORT).show()
            }
            true
        }

        binding.btnGuardar.setOnClickListener {
            prefs.edit()
                .putString("clave", binding.etNuevaClave.text.toString())
                .putString("mensaje", binding.etMensaje.text.toString())
                .putString("mensaje_premio", binding.etMensajePremio.text.toString())
                .apply()

            Toast.makeText(this, "Guardado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
