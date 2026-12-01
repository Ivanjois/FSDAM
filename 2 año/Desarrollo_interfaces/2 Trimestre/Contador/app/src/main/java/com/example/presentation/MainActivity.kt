package com.example.presentation

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.contador.databinding.ActivityMainBinding
import com.example.presentation.contador.CounterViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: CounterViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupListeners()
        observeUiState()
    }

    private fun setupListeners() {
        binding.btnPlus.setOnClickListener { viewModel.onIncrement() }
        binding.btnMinus.setOnClickListener { viewModel.onDecrement() }
    }

    private fun observeUiState() {
        viewModel.uiState.observe(this) { state ->
            binding.tvCount.text = state.count.toString()
            binding.btnMinus.isEnabled = state.canDecrement
        }
    }
}