
package com.bjdev.hangmangame.hanged.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.bjdev.hangmangame.hanged.domain.entities.WordItem
import com.bjdev.hangmangame.hanged.data.repositories.HangedRepository
import com.bjdev.hangmangame.hanged.presentation.screens.HangedUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HangedViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HangedUiState())
    val uiState = _uiState.asStateFlow()

    private var currentWord: String = ""

    init {
        startGame()
    }

    fun startGame(word: WordItem? = null) {
        val wordItem = word ?: HangedRepository.getRandomWord()
        currentWord = wordItem.word.uppercase()

        _uiState.update {
            it.copy(
                hint = wordItem.hint,
                maskedWord = getMaskedWord(emptySet()),
                gameOver = false,
                lives = 6,
                guessedLetters = emptySet(),
                isWinner = false
            )
        }
    }

    fun guessLetter(letter: Char) {
        val upperLetter = letter.uppercaseChar()

        // No permitir adivinar la misma letra dos veces
        if (_uiState.value.guessedLetters.contains(upperLetter)) {
            return
        }

        // No permitir jugar si el juego terminó
        if (_uiState.value.gameOver) {
            return
        }

        val newGuessedLetters = _uiState.value.guessedLetters + upperLetter
        val isCorrect = currentWord.contains(upperLetter)
        val newLives = if (isCorrect) _uiState.value.lives else _uiState.value.lives - 1
        val newMaskedWord = getMaskedWord(newGuessedLetters)
        val isWinner = !newMaskedWord.contains("_")
        val gameOver = newLives == 0 || isWinner

        _uiState.update {
            it.copy(
                guessedLetters = newGuessedLetters,
                lives = newLives,
                maskedWord = newMaskedWord,
                gameOver = gameOver,
                isWinner = isWinner
            )
        }
    }

    private fun getMaskedWord(guessedLetters: Set<Char>): String {
        return currentWord.map { char ->
            if (char == ' ') {
                " "
            } else if (guessedLetters.contains(char)) {
                char.toString()
            } else {
                "_"
            }
        }.joinToString(" ")
    }

    fun isLetterGuessed(letter: Char): Boolean {
        return _uiState.value.guessedLetters.contains(letter.uppercaseChar())
    }

    fun resetGame() {
        startGame()
    }
}