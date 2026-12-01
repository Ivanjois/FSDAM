package com.example.contador.presentation.counter

data class CounterUiState(
    val count: Int = 0,
    val canDecrement: Boolean = false
)