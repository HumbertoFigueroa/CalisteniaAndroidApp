package com.example.calistenia

data class Sesion(
    val id: Int,
    val fecha: Long,           // timestamp en milisegundos
    val rutinaId: Int,
    val rutinaNombre: String,
    val duracionMinutos: Int,
    val ejerciciosCompletados: Int
)
