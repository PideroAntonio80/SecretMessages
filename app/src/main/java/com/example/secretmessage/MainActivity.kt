package com.example.secretmessage

import android.content.Intent
import android.content.SharedPreferences
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.Gravity
import android.view.animation.AlphaAnimation
import android.view.animation.Animation
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import com.example.secretmessage.databinding.ActivityMainBinding
import com.example.secretmessage.mathproblems.MathProblemActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: SharedPreferences

    private var clave: String = ""
    private var mensaje: String = ""

    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = getSharedPreferences("secret_prefs", MODE_PRIVATE)

        // 👻 FAB OCULTO AL INICIO
        binding.fabSettings.hide()

        // 🔓 GESTO SECRETO: pulsación larga en el fondo
        binding.root.setOnLongClickListener {
            binding.fabSettings.show()
            true
        }

        // 🔐 BOTÓN COMPROBAR
        binding.btnComprobar.setOnClickListener {
            val texto = binding.etClave.text.toString()

            if (texto == clave) {
                sonidoExito()
                animacionExito()
                mostrarMensaje()
            } else {
                sonidoError()
                vibrar()
                limpiarCampo()
                mostrarError()
            }
        }

        // ⚙️ AJUSTES
        binding.fabSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        clave = prefs.getString("clave", "1234")!!
        mensaje = prefs.getString("mensaje", "Mensaje secreto")!!
    }

    // =====================
    // 🔧 FUNCIONES AUXILIARES
    // =====================

    private fun limpiarCampo() {
        binding.etClave.text?.clear()
        binding.etClave.requestFocus()
    }

    private fun mostrarError() {
        val textoDivertido = TextView(this).apply {
            text = "Has fallao bacalao!! 🐟\n¡Inténtalo otra vez!"
            textSize = 26f
            gravity = Gravity.CENTER
            setPadding(48, 56, 48, 24)
            // Usa la fuente divertida que ya tienes en res/font
            typeface = ResourcesCompat.getFont(context, R.font.mountains_of_christmas_bold)
        }

        AlertDialog.Builder(this)
            .setView(textoDivertido)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun mostrarMensaje() {
        AlertDialog.Builder(this)
            .setTitle("🎉 Mensaje")
            .setMessage(mensaje)
            .setCancelable(false) // Evita que cierre el diálogo tocando fuera sin pulsar OK
            .setPositiveButton("OK") { _, _ ->
                val intent = Intent(this, MathProblemActivity::class.java)
                intent.putExtra("PROBLEMA_INDEX", 0) // Empezamos por el primer problema (índice 0)
                startActivity(intent)
            }
            .show()
    }

    private fun vibrar() {
        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(
                    200,
                    VibrationEffect.DEFAULT_AMPLITUDE
                )
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(200)
        }
    }

    private fun animacionExito() {
        val fade = AlphaAnimation(0f, 1f).apply {
            duration = 500
            repeatMode = Animation.REVERSE
            repeatCount = 1
        }
        binding.btnComprobar.startAnimation(fade)
    }

    private fun sonidoExito() {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(this, R.raw.success)
        mediaPlayer?.start()
    }

    private fun sonidoError() {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(this, R.raw.fail)
        mediaPlayer?.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
