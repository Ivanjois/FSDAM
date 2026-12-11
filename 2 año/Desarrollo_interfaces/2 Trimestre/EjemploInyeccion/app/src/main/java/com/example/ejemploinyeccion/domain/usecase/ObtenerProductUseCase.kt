package com.example.ejemploinyeccion.domain.usecase

import com.example.ejemploinyeccion.data.ProductoRepository

class ObtenerProductUseCase (
    private val repository: ProductoRepository
){


    fun getProducts() = repository.obtener()
}
