package com.example.ejemploinyeccion.presentation

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ejemploinyeccion.R
import com.example.ejemploinyeccion.data.ProductoRepository
import com.example.ejemploinyeccion.domain.usecase.AgregarProductUseCase
import com.example.ejemploinyeccion.domain.usecase.ObtenerProductUseCase

class MainActivity : AppCompatActivity() {
    private val vm: ProductViewModel by viewModels {
        viewModelFactory {
            initializer {
                val repository = ProductoRepository()
                val agregarUC = AgregarProductUseCase(repository)

                val obteberUC = ObtenerProductUseCase(repository)
                ProductViewModel(agregarUC, obteberUC)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        vm.agregar("Teclado")
        vm.agregar("Ráton")
        println("mi respuesta es ${vm.obtener()}")
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}