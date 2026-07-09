package com.example.weatherapp.weatherConditions.data.remote.repository

import com.example.weatherapp.BuildConfig
import com.example.weatherapp.core.utils.NetworkResponse
import com.example.weatherapp.weatherConditions.data.remote.retrofit.RetrofitInstance
import com.example.weatherapp.location.domain.LocationTracker
import com.example.weatherapp.location.domain.Location
import com.example.weatherapp.weatherConditions.data.remote.WeatherApi
import com.example.weatherapp.weatherConditions.data.remote.mapper.toWeatherModel
import com.example.weatherapp.weatherConditions.domain.model.WeatherModel
import com.example.weatherapp.weatherConditions.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class WeatherRepositoryImp(
    private val locationTracker: LocationTracker
): WeatherRepository {
    override suspend fun getCurrentLocation(): Location? {
      return try {
          locationTracker.getCurrentLocation()
      }
      catch (e: Exception) {
          e.printStackTrace()
          null
      }
    }

    override suspend fun getWeather(location: Location?): Flow<NetworkResponse<WeatherModel>> {
        return flow {
            emit(NetworkResponse.Loading)
            if (location == null) {
                emit(NetworkResponse.Error("Couldn't get location!"))
                return@flow
            }
            try {
                val weatherCondition = RetrofitInstance.weatherApi.getWeather(
                    appKey = BuildConfig.OPENWEATHER_API_KEY,
                    latitude = location.latitude,
                    longitude = location.longitude
                ).toWeatherModel()
                emit(NetworkResponse.Success(weatherCondition))
                return@flow
            }
            catch (e: Exception) {
                emit(NetworkResponse.Error(e.message))
                return@flow
            }
        }
    }
}