package com.example.weatherapp.core.utils

sealed class NetworkResponse<out T> {
    object Ready: NetworkResponse<Nothing>()
    data class Success<out T>(val data: T):NetworkResponse<T>()
    data class Error(val message: String?): NetworkResponse<Nothing>()
    object Loading: NetworkResponse<Nothing>()

}