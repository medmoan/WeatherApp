package com.example.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.weatherapp.location.data.repository.LocationTrackerImpl
import com.example.weatherapp.ui.theme.WeatherAppTheme
import com.example.weatherapp.weatherConditions.data.remote.repository.WeatherRepositoryImp
import com.example.weatherapp.weatherConditions.presentation.WeatherScreen
import com.example.weatherapp.weatherConditions.presentation.WeatherViewModel
import com.example.weatherapp.weatherConditions.presentation.WeatherViewModelFactory
import com.google.android.gms.location.LocationServices

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val locationClient = LocationServices.getFusedLocationProviderClient(this)

        val locationTracker =
            LocationTrackerImpl(
                this,
                locationClient
            )

        val repository =
            WeatherRepositoryImp(
                locationTracker
            )

        val factory =
            WeatherViewModelFactory(repository)

        val viewModel = ViewModelProvider(this, factory)[WeatherViewModel::class.java]

        setContent {
            WeatherAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WeatherScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}