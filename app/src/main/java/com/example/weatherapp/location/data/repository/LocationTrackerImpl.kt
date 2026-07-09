package com.example.weatherapp.location.data.repository

import android.annotation.SuppressLint
import android.content.Context
import android.location.LocationManager
import com.example.weatherapp.common.utils.hasLocationPermission
import com.example.weatherapp.location.domain.Location
import com.example.weatherapp.location.domain.LocationTracker
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class LocationTrackerImpl(
    private val context: Context,
    private val locationClient: FusedLocationProviderClient
): LocationTracker {
    @SuppressLint("MissingPermission")
    override suspend fun getCurrentLocation(): Location? {

            if (!context.hasLocationPermission()) {
                throw UnsupportedOperationException("Missing location permission")
            }
            val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
            val isGpsEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
            val isNetworkEnabled = locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)

            if (!isGpsEnabled && !isNetworkEnabled) {
                throw UnsupportedOperationException("GPS is disabled!")
            }
            return suspendCancellableCoroutine { continuation ->

                locationClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    null
                )
                    .addOnSuccessListener { location ->

                        if (location != null) {

                            continuation.resume(
                                Location(
                                    latitude = location.latitude.toString(),
                                    longitude = location.longitude.toString()
                                )
                            )
                        } else {
                            continuation.resume(null)
                        }
                    }
                    .addOnFailureListener {
                        continuation.resume(null)
                    }
            }
    }
}