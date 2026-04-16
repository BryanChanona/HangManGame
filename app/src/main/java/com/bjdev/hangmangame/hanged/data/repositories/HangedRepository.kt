package com.bjdev.hangmangame.hanged.data.repositories

import com.bjdev.hangmangame.hanged.domain.entities.WordItem

object HangedRepository {
    private val words = listOf(
        WordItem(hint = "Lenguaje de programación para Android", word = "KOTLIN"),
        WordItem(hint = "Framework de UI moderno de Android", word = "COMPOSE"),
        WordItem(hint = "Sistema operativo móvil de Google", word = "ANDROID"),
        WordItem(hint = "Lenguaje de marcado para web", word = "HTML"),
        WordItem(hint = "Animal con trompa", word = "ELEFANTE"),
        WordItem(hint = "Fruta tropical amarilla", word = "BANANA"),
        WordItem(hint = "Capital de Francia", word = "PARIS"),
        WordItem(hint = "Deporte con balón y canasta", word = "BASKETBALL"),
        WordItem(hint = "Instrumento musical de cuerdas", word = "GUITARRA"),
        WordItem(hint = "Planeta rojo", word = "MARTE"),
        WordItem(hint = "Bebida caliente de la mañana", word = "CAFE"),
        WordItem(hint = "Color del cielo", word = "AZUL"),
        WordItem(hint = "Mascota que ladra", word = "PERRO"),
        WordItem(hint = "Estación del año con flores", word = "PRIMAVERA"),
        WordItem(hint = "Continente más grande", word = "ASIA")
    )

    fun getRandomWord(): WordItem {
        return words.random()
    }

}
