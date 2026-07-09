package com.example.weatherapp.weatherConditions.data.remote

import com.example.weatherapp.weatherConditions.data.remote.model.WeatherDto

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("weather")
    suspend fun getWeather(
        @Query("lat") latitude: String,
        @Query("lon") longitude: String,
        @Query("appId") appKey: String,
        @Query("units") units: String = "metric"
    ): WeatherDto

}