package com.example.calistenia

data class Rutina(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val ejercicios: List<EjercicioEnRutina>
)

data class EjercicioEnRutina(
    val ejercicio: Ejercicio,
    val series: Int,
    val repeticiones: Int,
    val segundos: Int = 0  // para ejercicios de tiempo como planchas
)