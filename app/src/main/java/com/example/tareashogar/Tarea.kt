package com.example.tareashogar

data class Tarea(
    val id: String,
    val nombre: String,
    val zona: String,
    val categoria: String,
    val frecuencia_dias: String,
    val responsable: String,
    val prioridad: String,
    var veces_realizada: Int,
    val ultima_vez_realizada: String,
    var estado: String
)
