package com.example.weatherapp.weatherConditions.data.remote.retrofit

import com.example.weatherapp.weatherConditions.data.remote.WeatherApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private const val BASEURL = "https://api.openweathermap.org/data/2.5/"
    private fun getInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASEURL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    }
    val weatherApi: WeatherApi = getInstance()
        .create(WeatherApi::class.java)
}