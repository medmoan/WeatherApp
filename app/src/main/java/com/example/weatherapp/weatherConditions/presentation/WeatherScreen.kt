package com.example.weatherapp.weatherConditions.presentation

import android.Manifest
import android.R
import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Nightlight
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import coil3.compose.AsyncImage
import com.example.weatherapp.common.utils.formatTime
import com.example.weatherapp.common.utils.hasLocationPermission
import com.example.weatherapp.core.utils.NetworkResponse
import com.example.weatherapp.weatherConditions.domain.model.WeatherModel
import com.example.weatherapp.weatherConditions.presentation.components.WeatherInfoCard
import com.example.weatherapp.weatherConditions.presentation.components.weatherBackground

@Composable
fun WeatherScreen(
    modifier: Modifier = Modifier,
    viewModel: WeatherViewModel
) {
    val context = LocalContext.current
    val activity = context as Activity
    var showRationaleDialog by remember { mutableStateOf(false) }
    val weatherResult by viewModel.weatherResult.observeAsState()
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            viewModel.getWeather()
        } else {
            showRationaleDialog =
                ActivityCompat
                    .shouldShowRequestPermissionRationale(
                        activity,
                        Manifest.permission.ACCESS_FINE_LOCATION
                    )
        }
    }

    LaunchedEffect(Unit) {
        if (context.hasLocationPermission()) {
            viewModel.getWeather()
        } else {
            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (val res = weatherResult) {
            is NetworkResponse.Ready -> Unit
            is NetworkResponse.Error -> Text(text = res.message ?: "Error occurred")
            is NetworkResponse.Loading -> CircularProgressIndicator()
            is NetworkResponse.Success -> {
                Box(
                    modifier = modifier
                        .fillMaxSize()
                        .background(weatherBackground(res.data.conditionText))
                ) {
                    WeatherDetails(res.data)
                }
            }
            else -> Unit
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
private fun WeatherDetails(
    data: WeatherModel
) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )

                Spacer(Modifier.width(4.dp))

                Text(
                    text = data.name + ", " + data.country,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = formatTime(data.date.toLong()),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.inversePrimary
            )
        }
        Spacer(Modifier.height(16.dp))
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AsyncImage(
                model = "https://openweathermap.org/img/wn/${data.conditionIcon}@4x.png",
                contentDescription = data.conditionText,
                modifier = Modifier.size(120.dp)
            )

            Text(
                text = "${data.temperature}°",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = data.conditionText,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(
            modifier =  Modifier.height(14.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            WeatherInfoCard(
                modifier = Modifier.weight(1f),
                title = "Humidity",
                value = data.humidity + "%",
                icon = Icons.Default.WaterDrop
            )

            WeatherInfoCard(
                modifier = Modifier.weight(1f),
                title = "Wind",
                value = String.format("%.2f km/h", data.windSpeed.toFloat() * 3.6f),
                icon = Icons.Default.Air
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            WeatherInfoCard(
                modifier = Modifier.weight(1f),
                title = "Sunrise",
                value = formatTime(data.sunrise.toLong()),
                icon = Icons.Default.WbSunny
            )
            WeatherInfoCard(
                modifier = Modifier.weight(1f),
                title = "Sunset",
                value = formatTime(data.sunset.toLong()),
                icon = Icons.Default.Nightlight
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            WeatherInfoCard(
                modifier = Modifier.weight(1f),
                title = "Pressure",
                value = data.pressure + " hPa",
                icon = Icons.Default.Speed
            )
            WeatherInfoCard(
                modifier = Modifier.weight(1f),
                title = "Sea level",
                value = data.seaLevel + " hPa",
                icon = Icons.Default.Waves
            )


        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

