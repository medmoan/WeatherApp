package com.example.weatherapp.weatherConditions.data.remote.model

data class Weather(
    val description: String,
    val icon: String,
    val id: Int,
    val main: String
)