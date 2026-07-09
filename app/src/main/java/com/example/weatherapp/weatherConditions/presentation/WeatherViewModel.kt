package com.example.weatherapp.weatherConditions.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.core.utils.NetworkResponse
import com.example.weatherapp.location.domain.Location
import com.example.weatherapp.weatherConditions.domain.model.WeatherModel
import com.example.weatherapp.weatherConditions.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val weatherRepository: WeatherRepository,
): ViewModel() {
    private val _weatherResult = MutableStateFlow<NetworkResponse<WeatherModel>>(NetworkResponse.Ready)
    val weatherResult = _weatherResult.asLiveData()

    fun getWeather() {
        viewModelScope.launch {
            var location: Location?
            try {
                location = weatherRepository.getCurrentLocation()
            } catch (e: Exception) {
                e.printStackTrace()
                location = null
            }
            weatherRepository.getWeather(location).collect { result ->
                _weatherResult.value = result
            }
        }
    }
}