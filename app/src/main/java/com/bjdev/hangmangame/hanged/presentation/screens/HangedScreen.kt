package com.bjdev.hangmangame.hanged.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bjdev.hangmangame.hanged.presentation.components.HangmanDrawing
import com.bjdev.hangmangame.hanged.presentation.viewmodel.HangedViewModel

@Composable
fun HangedScreen(
    viewModel: HangedViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // TÍTULO
        Text(
            text = "HANGMAN",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF222222)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // VIDAS
        Text(
            text = "Vidas: ${uiState.lives} / 6",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (uiState.lives <= 2) Color.Red else Color(0xFF555555)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // PISTA
        Surface(
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 4.dp,
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Pista: ${uiState.hint}",
                modifier = Modifier.padding(16.dp),
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // MUÑECO DEL AHORCADO
        Surface(
            modifier = Modifier.size(220.dp),
            color = Color(0xFFE3F2FD),
            shape = RoundedCornerShape(12.dp),
            tonalElevation = 4.dp
        ) {
            HangmanDrawing(mistakes = 6 - uiState.lives)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // PALABRA
        Text(
            text = uiState.maskedWord,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp,
            color = Color(0xFF222222)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // MENSAJE DE JUEGO TERMINADO
        if (uiState.gameOver) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                color = if (uiState.isWinner) Color(0xFF4CAF50) else Color(0xFFF44336),
                shape = RoundedCornerShape(12.dp),
                tonalElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (uiState.isWinner) "¡GANASTE!" else "PERDISTE",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { viewModel.resetGame() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = if (uiState.isWinner) Color(0xFF4CAF50) else Color(0xFFF44336)
                        )
                    ) {
                        Text("Jugar de nuevo")
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.weight(1f))

        val keyboardRows = listOf(
            listOf("A", "B", "C", "D", "E", "F"),
            listOf("G", "H", "I", "J", "K", "L"),
            listOf("M", "N", "Ñ", "O", "P", "Q"),
            listOf("R", "S", "T", "U", "V", "W"),
            listOf("X", "Y", "Z")
        )

        // TECLADO
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            tonalElevation = 3.dp,
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                keyboardRows.forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        row.forEach { label ->
                            val isGuessed = viewModel.isLetterGuessed(label[0])
                            Button(
                                onClick = { viewModel.guessLetter(label[0]) },
                                enabled = !isGuessed && !uiState.gameOver,
                                modifier = Modifier
                                    .padding(horizontal = 4.dp)
                                    .width(36.dp)
                                    .height(44.dp),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isGuessed) Color.Gray else Color(0xFF2196F3),
                                    disabledContainerColor = Color.LightGray
                                )
                            ) {
                                Text(
                                    text = label,
                                    fontSize = 16.sp,
                                    textAlign = TextAlign.Center,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

