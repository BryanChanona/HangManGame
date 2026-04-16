package com.bjdev.hangmangame.hanged.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun HangmanDrawing(
    mistakes: Int,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        val strokeWidth = 8f
        val color = Color(0xFF333333)

        // Base
        if (mistakes >= 1) {
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.1f, canvasHeight * 0.9f),
                end = Offset(canvasWidth * 0.5f, canvasHeight * 0.9f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )
        }

        // Poste vertical
        if (mistakes >= 2) {
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.2f, canvasHeight * 0.9f),
                end = Offset(canvasWidth * 0.2f, canvasHeight * 0.1f),
                strokeWidth = strokeWidth, //Grosor
                cap = StrokeCap.Round
            )
        }

        // Poste horizontal
        if (mistakes >= 3) {
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.2f, canvasHeight * 0.1f),
                end = Offset(canvasWidth * 0.6f, canvasHeight * 0.1f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )
        }

        // Cuerda
        if (mistakes >= 4) {
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.6f, canvasHeight * 0.1f),
                end = Offset(canvasWidth * 0.6f, canvasHeight * 0.2f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )
        }

        // Cabeza
        if (mistakes >= 5) {
            drawCircle(
                color = color,
                radius = canvasHeight * 0.08f,
                center = Offset(canvasWidth * 0.6f, canvasHeight * 0.3f),
                style = Stroke(width = strokeWidth)
            )
        }

        // Cuerpo
        if (mistakes >= 6) {
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.6f, canvasHeight * 0.38f),
                end = Offset(canvasWidth * 0.6f, canvasHeight * 0.6f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )

            // Brazo izquierdo
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.6f, canvasHeight * 0.45f),
                end = Offset(canvasWidth * 0.5f, canvasHeight * 0.5f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )

            // Brazo derecho
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.6f, canvasHeight * 0.45f),
                end = Offset(canvasWidth * 0.7f, canvasHeight * 0.5f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )

            // Pierna izquierda
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.6f, canvasHeight * 0.6f),
                end = Offset(canvasWidth * 0.5f, canvasHeight * 0.75f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )

            // Pierna derecha
            drawLine(
                color = color,
                start = Offset(canvasWidth * 0.6f, canvasHeight * 0.6f),
                end = Offset(canvasWidth * 0.7f, canvasHeight * 0.75f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun HangmanDrawingPreview() {
    HangmanDrawing(mistakes = 6)
}