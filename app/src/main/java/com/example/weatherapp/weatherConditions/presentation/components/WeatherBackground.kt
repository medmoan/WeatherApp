package com.example.weatherapp.weatherConditions.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
@Composable
fun weatherBackground(condition: String): Brush {

    return when {

        condition.contains("sun", true) ->
            Brush.verticalGradient(
                listOf(
                    Color(0xFF4FC3F7),
                    Color(0xFF81D4FA),
                    Color(0xFFFFF59D)
                )
            )

        condition.contains("cloud", true) ->
            Brush.verticalGradient(
                listOf(
                    Color(0xFF607D8B),
                    Color(0xFF90A4AE),
                    Color(0xFFCFD8DC)
                )
            )

        condition.contains("rain", true) ->
            Brush.verticalGradient(
                listOf(
                    Color(0xFF1A237E),
                    Color(0xFF3949AB),
                    Color(0xFF5C6BC0)
                )
            )

        else ->
            Brush.verticalGradient(
                listOf(
                    MaterialTheme.colorScheme.primary,
                    MaterialTheme.colorScheme.surface
                )
            )
    }
}