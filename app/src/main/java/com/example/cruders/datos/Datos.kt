package com.example.cruders.datos

import com.example.cruders.modelo.Game
import com.example.cruders.R

object Datos {
    val gameList = listOf(
        Game(1, "Call of Duty", 1399.00, R.drawable.cod, category = "Físico", isOffer = false),
        Game(2, "Elden Ring / Dark Souls", 899.00, R.drawable.dark, category = "Digital", isOffer = true), // ¡En oferta!
        Game(3, "Mario Kart 8 Deluxe", 1299.00, R.drawable.kar, category = "Físico", isOffer = false),
        Game(4, "Resident Evil 4", 599.00, R.drawable.red, category = "Digital", isOffer = true),  // ¡En oferta!
        Game(5, "Warhammer: Space Marine", 1499.00, R.drawable.space, category = "Físico", isOffer = false),
        Game(6, "Uncharted Collection", 899.00, R.drawable.unchar, category = "Digital", isOffer = false)
    )

    val cartList = listOf(
        gameList[0],
        gameList[3],
        gameList[4]
    )
}