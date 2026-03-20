package com.example.comprarecycleview

import java.io.Serializable

data class Producto(
    val nombre: String,
    val precio: Double,
    val imagen: Int,
    var cantidad: Int = 0
) : Serializable
