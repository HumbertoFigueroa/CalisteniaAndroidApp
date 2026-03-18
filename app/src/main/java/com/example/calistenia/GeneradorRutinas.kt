package com.example.calistenia

object GeneradorRutinas {

    fun generarRutinaSemanal(perfil: PerfilUsuario): List<Rutina> {
        val imc = perfil.peso / (perfil.altura * perfil.altura)
        val nivel = when {
            imc > 30 -> 1      // sobrepeso → ejercicios más suaves
            imc < 18 -> 1      // bajo peso → empezar suave
            else -> 2          // peso normal → nivel básico-intermedio
        }

        val diasRutinas = mutableListOf<Rutina>()
        val diasPorSemana = perfil.diasDisponibles

        when (perfil.objetivo) {

            Objetivo.PERDER_GRASA -> {
                val ejerciciosCardio = listOf(
                    EjercicioEnRutina(buscar("Sentadilla explosiva"), 4, 15),
                    EjercicioEnRutina(buscar("Flexiones"), 4, 12),
                    EjercicioEnRutina(buscar("Zancadas explosivas con cambio"), 3, 20),
                    EjercicioEnRutina(buscar("Plancha abdominal"), 3, 0, 30),
                    EjercicioEnRutina(buscar("Fondos"), 3, 12),
                    EjercicioEnRutina(buscar("Sentadilla"), 3, 20)
                )
                repeat(diasPorSemana) { dia ->
                    diasRutinas.add(Rutina(
                        id = dia + 1,
                        nombre = "Circuito quema grasa — Día ${dia + 1}",
                        descripcion = "Alta intensidad · Descanso 30 seg entre series",
                        ejercicios = ejerciciosCardio.shuffled().take(4)
                    ))
                }
            }

            Objetivo.GANAR_MUSCULO -> {
                val diasSplit = when (diasPorSemana) {
                    1, 2 -> listOf("Full body")
                    3 -> listOf("Empuje", "Tirón", "Pierna")
                    else -> listOf("Empuje", "Tirón", "Pierna", "Full body")
                }
                diasSplit.forEachIndexed { index, tipo ->
                    val ejercicios = ejerciciosPorTipo(tipo, nivel)
                    diasRutinas.add(Rutina(
                        id = index + 1,
                        nombre = "$tipo — Día ${index + 1}",
                        descripcion = "Fuerza · 4 series · Descanso 90 seg",
                        ejercicios = ejercicios
                    ))
                }
            }

            Objetivo.MEJORAR_RESISTENCIA -> {
                val ejerciciosResistencia = listOf(
                    EjercicioEnRutina(buscar("Australian chin ups"), 5, 15),
                    EjercicioEnRutina(buscar("Flexiones"), 5, 20),
                    EjercicioEnRutina(buscar("Sentadilla"), 5, 25),
                    EjercicioEnRutina(buscar("Fondos"), 4, 15),
                    EjercicioEnRutina(buscar("Plancha abdominal"), 4, 0, 45),
                    EjercicioEnRutina(buscar("Zancadas"), 4, 20)
                )
                repeat(diasPorSemana) { dia ->
                    diasRutinas.add(Rutina(
                        id = dia + 1,
                        nombre = "Resistencia — Día ${dia + 1}",
                        descripcion = "Alto volumen · Descanso mínimo",
                        ejercicios = ejerciciosResistencia.shuffled().take(5)
                    ))
                }
            }

            Objetivo.APRENDER_TRUCOS -> {
                val progresiones = listOf(
                    listOf(
                        EjercicioEnRutina(buscar("Flexiones"), 4, 10),
                        EjercicioEnRutina(buscar("Flexiones diamante"), 3, 8),
                        EjercicioEnRutina(buscar("Pseudo push ups"), 3, 8),
                        EjercicioEnRutina(buscar("Plancha abdominal"), 3, 0, 30)
                    ),
                    listOf(
                        EjercicioEnRutina(buscar("Dominadas pronas"), 4, 6),
                        EjercicioEnRutina(buscar("Australian pull ups"), 3, 12),
                        EjercicioEnRutina(buscar("Retracciones escapulares"), 3, 10),
                        EjercicioEnRutina(buscar("Dead hang"), 3, 0, 30)
                    ),
                    listOf(
                        EjercicioEnRutina(buscar("Fondos"), 4, 8),
                        EjercicioEnRutina(buscar("Fondos en barra"), 3, 6),
                        EjercicioEnRutina(buscar("Pike push ups"), 3, 8),
                        EjercicioEnRutina(buscar("Fondos inclinados"), 3, 10)
                    )
                )
                repeat(diasPorSemana) { dia ->
                    val bloque = progresiones[dia % progresiones.size]
                    diasRutinas.add(Rutina(
                        id = dia + 1,
                        nombre = "Progresión técnica — Día ${dia + 1}",
                        descripcion = "Enfoque en técnica · Calidad sobre cantidad",
                        ejercicios = bloque
                    ))
                }
            }
        }

        return diasRutinas
    }

    private fun buscar(nombre: String): Ejercicio {
        return BibliotecaEjercicios.todos.firstOrNull {
            it.nombre.equals(nombre, ignoreCase = true)
        } ?: BibliotecaEjercicios.todos.first()
    }

    private fun ejerciciosPorTipo(tipo: String, nivel: Int): List<EjercicioEnRutina> {
        return when (tipo) {
            "Empuje" -> listOf(
                EjercicioEnRutina(buscar("Flexiones"), 4, 10),
                EjercicioEnRutina(buscar("Fondos"), 4, 8),
                EjercicioEnRutina(buscar("Flexiones diamante"), 3, 8),
                EjercicioEnRutina(buscar("Pike push ups"), 3, 8)
            )
            "Tirón" -> listOf(
                EjercicioEnRutina(buscar("Dominadas pronas"), 4, 6),
                EjercicioEnRutina(buscar("Australian pull ups"), 3, 12),
                EjercicioEnRutina(buscar("Dominadas supinas"), 3, 6),
                EjercicioEnRutina(buscar("Retracciones escapulares"), 3, 10)
            )
            "Pierna" -> listOf(
                EjercicioEnRutina(buscar("Sentadilla"), 4, 15),
                EjercicioEnRutina(buscar("Zancadas"), 3, 12),
                EjercicioEnRutina(buscar("Bulgarian squat"), 3, 10),
                EjercicioEnRutina(buscar("Sentadilla sumo"), 3, 15)
            )
            else -> listOf(
                EjercicioEnRutina(buscar("Flexiones"), 3, 10),
                EjercicioEnRutina(buscar("Sentadilla"), 3, 15),
                EjercicioEnRutina(buscar("Fondos"), 3, 8),
                EjercicioEnRutina(buscar("Plancha abdominal"), 3, 0, 30)
            )
        }
    }
}