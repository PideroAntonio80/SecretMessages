package com.example.secretmessage.mathproblems

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.sin
import kotlin.random.Random

class SnowView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private data class Copo(
        var x: Float,
        var y: Float,
        val radio: Float,
        val velocidadY: Float,
        val balanceo: Float,
        var angulo: Float
    )

    private val copos = mutableListOf<Copo>()
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        style = Paint.Style.FILL
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        copos.clear()
        // Creamos 65 copos de distintos tamaños y velocidades
        val cantidad = if (isInEditMode) 20 else 65
        repeat(cantidad) {
            copos.add(crearCopo(w, h, inicioAleatorioY = true))
        }
    }

    private fun crearCopo(ancho: Int, alto: Int, inicioAleatorioY: Boolean): Copo {
        return Copo(
            x = Random.nextFloat() * ancho,
            y = if (inicioAleatorioY) Random.nextFloat() * alto else -20f,
            radio = Random.nextFloat() * 6f + 3f, // Tamaño entre 3 y 9 px
            velocidadY = Random.nextFloat() * 3f + 1.5f, // Velocidad de caída
            balanceo = Random.nextFloat() * 1.5f + 0.5f, // Movimiento lateral suave
            angulo = Random.nextFloat() * 6.28f
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (width == 0 || height == 0) return

        for (i in copos.indices) {
            val c = copos[i]

            // Hacemos los copos más pequeños ligeramente más transparentes para dar profundidad
            paint.alpha = if (c.radio < 5f) 140 else 220
            canvas.drawCircle(c.x, c.y, c.radio, paint)

            if (!isInEditMode) {
                // Actualizar posición
                c.y += c.velocidadY
                c.angulo += 0.03f
                c.x += sin(c.angulo) * c.balanceo

                // Si sale por abajo, vuelve a empezar arriba
                if (c.y > height + 20f) {
                    copos[i] = crearCopo(width, height, inicioAleatorioY = false)
                }
            }
        }

        // Vuelve a dibujar el siguiente fotograma (~60 FPS) solo fuera del editor
        if (!isInEditMode) {
            postInvalidateOnAnimation()
        }
    }
}
