package com.example.secretmessage.mathproblems

import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.Gravity
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import com.example.secretmessage.R
import com.example.secretmessage.databinding.ActivityMathProblemBinding

class MathProblemActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMathProblemBinding
    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMathProblemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val problemas = ProblemasRepository.listaProblemas
        val indiceActual = intent.getIntExtra("PROBLEMA_INDEX", 0)
        val problemaActual = problemas[indiceActual]

        binding.tvTituloProblema.text = "🎄 Reto ${indiceActual + 1} de ${problemas.size} 🎄"
        binding.tvEnunciado.text = problemaActual.enunciado

        binding.btnComprobarProblema.setOnClickListener {
            val respuestaUsuario = binding.etRespuesta.text.toString().trim().lowercase()

            if (problemaActual.respuestasValidas.contains(respuestaUsuario)) {
                val esUltimo = indiceActual == problemas.size - 1
                if (esUltimo) {
                    sonidoVictoria()
                } else {
                    sonidoExito()
                }
                mostrarAcierto(indiceActual, problemas.size, problemaActual.pistaFinal)
            } else {
                sonidoError()
                vibrar()
                binding.etRespuesta.text?.clear()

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
        }
    }

    private fun mostrarAcierto(indiceActual: Int, totalProblemas: Int, mensajeAcierto: String) {
        val esUltimo = indiceActual == totalProblemas - 1

        if (esUltimo) {
            // 1. Ocultar el teclado para que se vea toda la pantalla
            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(binding.etRespuesta.windowToken, 0)

            // 2. Lanzar la primera explosión de confeti limpio en pantalla
            binding.confettiView.lanzarConfeti()

            val prefs = getSharedPreferences("secret_prefs", MODE_PRIVATE)
            val ubicacionGuardada = prefs.getString("mensaje_premio", "") ?: ""
            val ubicacionPremio = ubicacionGuardada.ifBlank { "Debajo del árbol de Navidad 🎄" }
            val mensajeFinal = "🏆 ¡ENHORABUENA, CAMPEONA! Has superado todos los retos.\n\n🎁 $ubicacionPremio"

            // 3. Esperar 1.5 segundos para que disfrute el confeti y luego mostrar el premio
            Handler(Looper.getMainLooper()).postDelayed({
                if (!isFinishing) {
                    binding.confettiView.lanzarConfeti() // Segunda tanda al salir el mensaje
                    AlertDialog.Builder(this)
                        .setTitle("🏆 ¡RETO COMPLETADO!")
                        .setMessage(mensajeFinal)
                        .setCancelable(false)
                        .setPositiveButton("Terminar") { _, _ ->
                            finish()
                        }
                        .show()
                }
            }, 1500)
        } else {
            AlertDialog.Builder(this)
                .setTitle("🎉 ¡Correcto!")
                .setMessage(mensajeAcierto)
                .setCancelable(false)
                .setPositiveButton("Siguiente reto") { _, _ ->
                    val intent = Intent(this, MathProblemActivity::class.java)
                    intent.putExtra("PROBLEMA_INDEX", indiceActual + 1)
                    startActivity(intent)
                    finish()
                }
                .show()
        }
    }

    private fun vibrar() {
        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(200, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(200)
        }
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

    private fun sonidoVictoria() {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(this, R.raw.victory)
        mediaPlayer?.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
