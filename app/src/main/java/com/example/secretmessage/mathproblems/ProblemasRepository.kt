package com.example.secretmessage.mathproblems

object ProblemasRepository {

    val listaProblemas = listOf(
        // PROBLEMA 1
        Problema(
            enunciado = "Isabel tiene cuatro dados normales idénticos. En todo dado normal, las caras opuestas siempre suman 7 (el 1 está opuesto al 6, el 2 al 5 y el 3 al 4).\n\n" +
                    "Isabel apila los cuatro dados uno encima de otro formando una torre vertical sobre la mesa. Sabemos que la cara superior del dado que está más arriba de todos muestra un 4.\n\n" +
                    "Pregunta: ¿Cuánto suman en total todas las caras horizontales de los cuatro dados que quedan ocultas (es decir, las caras que se tocan entre sí y la cara que apoya directamente sobre la mesa)?",
            respuestasValidas = listOf("24"),
            pistaFinal = "¡Muy bien! Pasas al siguiente reto."
        ),

        // PROBLEMA 2
        Problema(
            enunciado = "La suma de las edades actuales de un padre, una madre y su hija es de 80 años. Dentro de 5 años, la edad del padre será exactamente el triple de la edad de la hija, y la madre tendrá 3 años menos que el padre.\n\n" +
                    "Pregunta: ¿Cuántos años tiene cada uno hoy?\n(Escríbelo en orden: Padre, Madre, Hija. Ejemplo: 40, 38, 10)",
            respuestasValidas = listOf("37, 34, 9", "37,34,9", "37 34 9", "37-34-9"),
            pistaFinal = "¡Exacto! Padre 37, Madre 34 e Hija 9."
        ),

        // PROBLEMA 3
        Problema(
            enunciado = "Tenemos un cuadrado grande cuyo perímetro es de 48 cm. Lo cortamos mediante líneas rectas en 4 rectángulos iguales (todos con la misma forma y tamaño, colocados en paralelo como si fueran las tiras de un código de barras).\n\n" +
                    "Pregunta: ¿Cuál es el perímetro de uno solo de esos rectángulos? (Escribe solo el número en cm)",
            respuestasValidas = listOf("30", "30 cm", "30cm"),
            pistaFinal = "¡Genial! Cada rectángulo tiene 30 cm de perímetro."
        ),

        // PROBLEMA 4
        Problema(
            enunciado = "En una fila para entrar al cine en Zaragoza hay varias personas. Si empiezas a contar desde el principio de la fila, Isabel ocupa el puesto 14. Si empiezas a contar desde el final de la fila hacia delante, Isabel ocupa el puesto 19.\n\n" +
                    "Pregunta: ¿Cuántas personas hay en total en la fila?",
            respuestasValidas = listOf("32", "32 personas"),
            pistaFinal = "¡Muy bien! No caíste en la trampa de contar a Isabel dos veces. ¡A por el último reto!"
        ),

        // PROBLEMA 5
        Problema(
            enunciado = "En el club de ajedrez del colegio se apuntan 6 amigos (Ana, Bruno, Carla, Diego, Elena y Fran) para jugar un minitorneo. Las reglas dicen que todos tienen que jugar contra todos una sola vez.\n\n" +
                    "Pregunta: ¿Cuántas partidas se jugarán en total en el torneo?",
            respuestasValidas = listOf("15", "15 partidas"),
            pistaFinal = "🏆 ¡ENHORABUENA, CAMPEONA! Has superado todos los retos.\n\nTu premio está escondido en: [ESCRIBE AQUÍ LA UBICACIÓN DEL PREMIO]"
        )
    )
}
