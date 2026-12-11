package com.example.ejemploinyeccion.data

class ProductoRepository {
    private val productos = mutableListOf<String>()
    fun agregar(nombre: String) {
        productos.add(nombre)
    }

    fun obtener() = productos.toList()
}