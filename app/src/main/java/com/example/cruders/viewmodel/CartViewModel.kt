package com.example.cruders.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cruders.database.AppDatabase
import com.example.cruders.database.CartEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val cartDao = AppDatabase.getDatabase(application).cartDao()

    private val _cartItems = MutableStateFlow<List<CartEntity>>(emptyList())
    val cartItems: StateFlow<List<CartEntity>> = _cartItems.asStateFlow()

    init {
        viewModelScope.launch {
            cartDao.getCartItems().collect { items ->
                _cartItems.value = items
            }
        }
    }

    fun addToCart(item: CartEntity) {
        viewModelScope.launch { cartDao.insertItem(item) }
    }

    fun removeFromCart(item: CartEntity) {
        viewModelScope.launch { cartDao.deleteItem(item) }
    }

    fun clearCart() {
        viewModelScope.launch { cartDao.clearCart() }
    }
}