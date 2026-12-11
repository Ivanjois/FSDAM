package com.example.ejemploinyeccion.presentation

import androidx.lifecycle.ViewModel
import com.example.ejemploinyeccion.domain.usecase.AgregarProductUseCase
import com.example.ejemploinyeccion.domain.usecase.ObtenerProductUseCase

class ProductViewModel(
    private val agregarUC: AgregarProductUseCase,
    private val obtenerUC: ObtenerProductUseCase
) : ViewModel() {

    fun agregar(nombre: String) = agregarUC.add(nombre)
    fun obtener() = obtenerUC.getProducts()
}