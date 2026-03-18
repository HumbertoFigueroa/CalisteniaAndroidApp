package com.example.calistenia

data class PerfilUsuario(
    val peso: Float,
    val altura: Float,
    val objetivo: Objetivo,
    val diasDisponibles: Int
)

enum class Objetivo(val titulo: String, val descripcion: String) {
    PERDER_GRASA("Perder grasa", "Circuitos de alta intensidad"),
    GANAR_MUSCULO("Ganar músculo", "Series pesadas con descanso"),
    MEJORAR_RESISTENCIA("Mejorar resistencia", "Alto volumen, poco descanso"),
    APRENDER_TRUCOS("Aprender trucos", "Progresiones técnicas")
}