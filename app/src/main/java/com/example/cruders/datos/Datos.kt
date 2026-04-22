package com.example.cruders.datos

import androidx.compose.runtime.mutableStateListOf
import com.example.cruders.modelo.Game
import com.example.cruders.R

data class CartItem(
    val game: Game,
    val format: String,
    val platform: String
)

object Datos {
    data class UserData(val name: String, val email: String)
    var currentUser = UserData("Jugador Invitado", "invitado@cruders.com")

    val gameList = listOf(
        Game(1, "Call of Duty", 1399.00, R.drawable.cod, category = "Físico", isOffer = false),
        Game(2, "Doom: The Darck Age", 899.00, R.drawable.dark, category = "Digital", isOffer = true),
        Game(3, "Mario Kart 8 Deluxe", 1299.00, R.drawable.kar, category = "Físico", isOffer = false),
        Game(4, "Resident Evil 4", 599.00, R.drawable.red, category = "Digital", isOffer = true),
        Game(5, "Warhammer: Space Marine", 1499.00, R.drawable.space, category = "Físico", isOffer = false),
        Game(6, "Uncharted Collection", 899.00, R.drawable.unchar, category = "Digital", isOffer = false)
    )


    val cartList = mutableStateListOf<CartItem>()

    fun agregarAlCarrito(item: CartItem) {
        cartList.add(item)
    }

    fun eliminarDelCarrito(item: CartItem) {
        cartList.remove(item)
    }

    fun vaciarCarrito() {
        cartList.clear()
    }
}