package com.example.weatherapp.weatherConditions.data.remote.mapper

import com.example.weatherapp.weatherConditions.data.remote.model.WeatherDto
import com.example.weatherapp.weatherConditions.domain.model.WeatherModel

fun WeatherDto.toWeatherModel(): WeatherModel {
    return WeatherModel(
        name = name,
        country = sys.country,
        conditionIcon = weather[0].icon,
        conditionText = weather[0].main,
        date = dt.toString(),
        temperature = main.temp.toString(),
        humidity = main.humidity.toString(),
        windSpeed = wind.speed.toString(),
        pressure = main.pressure.toString(),
        sunrise = sys.sunrise.toString(),
        sunset = sys.sunset.toString(),
        seaLevel = main.sea_level.toString()

    )
}