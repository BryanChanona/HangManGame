package com.bjdev.hangmangame.hanged.presentation.screens

data class HangedUiState(
    val hint: String = "",
    val maskedWord: String = "",
    val gameOver: Boolean = false,
    val lives: Int = 6,
    val guessedLetters: Set<Char> = emptySet(),
    val isWinner: Boolean = false
)