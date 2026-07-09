package com.example.weatherapp.weatherConditions.domain.model

data class WeatherModel(
    val name: String,
    val country: String,
    val conditionIcon: String,
    val conditionText: String,
    val date: String,
    val temperature: String,
    val humidity: String,
    val windSpeed: String,
    val pressure: String,
    val sunrise: String,
    val sunset: String,
    val seaLevel: String
)