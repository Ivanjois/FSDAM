package com.example.dragonballivan.data

import com.example.dragonballivan.model.DragonBallCharacter

/**
 * Repositorio con la lista de personajes de Dragon Ball.
 * Los elementos se mantienen desordenados a propósito para ordenarlos dinámicamente en la interfaz.
 */
object CharacterRepository {
    fun getCharacters(): List<DragonBallCharacter> = listOf(
        DragonBallCharacter("Vegeta", "Saiyan"),
        DragonBallCharacter("Bulma", "Humana"),
        DragonBallCharacter("Piccolo", "Namekiano"),
        DragonBallCharacter("Goku", "Saiyan"),
        DragonBallCharacter("Freezer", "Raza de Freezer"),
        DragonBallCharacter("Krilin", "Humano"),
        DragonBallCharacter("Androide 18", "Androide"),
        DragonBallCharacter("Cell", "Bioandroide"),
        DragonBallCharacter("Gohan", "Medio Saiyan"),
        DragonBallCharacter("Beerus", "Dios de la Destrucción"),
        DragonBallCharacter("Trunks", "Medio Saiyan"),
        DragonBallCharacter("Majin Buu", "Majin"),
        DragonBallCharacter("Dende", "Namekiano"),
        DragonBallCharacter("Raditz", "Saiyan"),
        DragonBallCharacter("Chi-Chi", "Humana"),
        DragonBallCharacter("Whis", "Ángel"),
        DragonBallCharacter("Goten", "Medio Saiyan"),
        DragonBallCharacter("Nappa", "Saiyan"),
        DragonBallCharacter("Videl", "Humana"),
        DragonBallCharacter("Androide 17", "Androide"),
        DragonBallCharacter("Hit", "Alienígena"),
        DragonBallCharacter("Ten Shin Han", "Humano"),
        DragonBallCharacter("Zarbon", "Alienígena"),
        DragonBallCharacter("Roshi", "Humano"),
        DragonBallCharacter("Bardock", "Saiyan"),
        DragonBallCharacter("Pan", "Cuarto de Saiyan"),
        DragonBallCharacter("Yamcha", "Humano"),
        DragonBallCharacter("Kaioshin", "Shinjin"),
        DragonBallCharacter("Dodoria", "Alienígena"),
        DragonBallCharacter("Shenron", "Dragón"),
        DragonBallCharacter("Lunch", "Humana"),
        DragonBallCharacter("Cooler", "Raza de Freezer"),
        DragonBallCharacter("Jiren", "Alienígena"),
        DragonBallCharacter("Mr. Satán", "Humano"),
        DragonBallCharacter("Nail", "Namekiano"),
        DragonBallCharacter("Uub", "Humano"),
        DragonBallCharacter("Champa", "Dios de la Destrucción"),
        DragonBallCharacter("Oolong", "Animal"),
        DragonBallCharacter("Toppo", "Alienígena"),
        DragonBallCharacter("Broly", "Saiyan")
    )
}
