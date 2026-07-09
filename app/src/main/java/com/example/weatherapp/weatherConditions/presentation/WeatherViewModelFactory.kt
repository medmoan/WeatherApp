package com.example.weatherapp.weatherConditions.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.weatherapp.weatherConditions.domain.repository.WeatherRepository

class WeatherViewModelFactory(
    private val weatherRepository: WeatherRepository,
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
            return WeatherViewModel(weatherRepository) as T
        }
        throw IllegalArgumentException("ViewModel not found!")
    }
}