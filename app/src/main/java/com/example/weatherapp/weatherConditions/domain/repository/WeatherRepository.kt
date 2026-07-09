package com.example.weatherapp.weatherConditions.domain.repository

import com.example.weatherapp.core.utils.NetworkResponse
import com.example.weatherapp.location.domain.Location
import com.example.weatherapp.weatherConditions.domain.model.WeatherModel
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    suspend fun getCurrentLocation(): Location?
    suspend fun getWeather(location: Location?): Flow<NetworkResponse<WeatherModel>>
}