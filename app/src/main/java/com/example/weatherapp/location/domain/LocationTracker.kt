package com.example.weatherapp.location.domain


interface LocationTracker {
    suspend fun getCurrentLocation(): Location?
}