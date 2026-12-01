package com.example.presentation.contador

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.contador.presentation.counter.CounterUiState

class CounterViewModel : ViewModel() {
    private val _uiState = MutableLiveData(CounterUiState())
    val uiState: LiveData<CounterUiState> get() = _uiState
    fun onIncrement() {
        updateCount(currentCount() + 1)
    }
    fun onDecrement() {
        if (currentCount() > 0) updateCount(currentCount() - 1)
    }
    fun onReset() {
        updateCount(0)
    }
    private fun currentCount() = _uiState.value?.count ?: 0
    private fun updateCount(newCount: Int) {
        _uiState.value = CounterUiState(
            count = newCount,
            canDecrement = newCount > 0
        )
    }
}