package com.example.ejemploinyeccion.domain.usecase

import com.example.ejemploinyeccion.data.ProductoRepository


class AgregarProductUseCase(
    private val repository: ProductoRepository
) {
    fun add(nombre: String) {
        repository.agregar(nombre)
    }
}