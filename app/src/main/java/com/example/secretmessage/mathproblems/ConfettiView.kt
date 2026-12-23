package com.example.secretmessage.mathproblems

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

class ConfettiView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private data class Particula(
        var x: Float,
        var y: Float,
        var vx: Float,
        var vy: Float,
        val ancho: Float,
        val alto: Float,
        val color: Int,
        var rotacion: Float,
        val velRotacion: Float
    )

    private val particulas = mutableListOf<Particula>()
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var activo = false

    // Colores festivos: Dorado, Rojo Navidad, Verde Pino, Blanco y Azul Hielo
    private val coloresNavidad = listOf(
        Color.parseColor("#FFD700"),
        Color.parseColor("#D32F2F"),
        Color.parseColor("#388E3C"),
        Color.WHITE,
        Color.parseColor("#4FC3F7")
    )

    fun lanzarConfeti() {
        if (width == 0 || height == 0) return
        particulas.clear()

        val centroX = width / 2f
        val inicioY = height * 0.35f

        // Creamos 120 papelitos que salen disparados hacia arriba y los lados
        repeat(120) {
            val angulo = Random.nextDouble(0.0, Math.PI * 2)
            val fuerza = Random.nextFloat() * 18f + 6f
            particulas.add(
                Particula(
                    x = centroX,
                    y = inicioY,
                    vx = (cos(angulo) * fuerza).toFloat(),
                    vy = (sin(angulo) * fuerza).toFloat() - 10f, // Impulso inicial hacia arriba
                    ancho = Random.nextFloat() * 14f + 8f,
                    alto = Random.nextFloat() * 8f + 5f,
                    color = coloresNavidad.random(),
                    rotacion = Random.nextFloat() * 360f,
                    velRotacion = Random.nextFloat() * 12f - 6f
                )
            )
        }

        activo = true
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (!activo || particulas.isEmpty()) return

        var quedanEnPantalla = false

        for (p in particulas) {
            if (p.y < height + 50f) {
                quedanEnPantalla = true

                // Física: gravedad y rozamiento con el aire
                p.vy += 0.55f
                p.vx *= 0.98f
                p.x += p.vx
                p.y += p.vy
                p.rotacion += p.velRotacion

                paint.color = p.color
                canvas.save()
                canvas.translate(p.x, p.y)
                canvas.rotate(p.rotacion)
                canvas.drawRect(-p.ancho / 2, -p.alto / 2, p.ancho / 2, p.alto / 2, paint)
                canvas.restore()
            }
        }

        if (quedanEnPantalla) {
            postInvalidateOnAnimation()
        } else {
            activo = false
        }
    }
}
