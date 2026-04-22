package com.example.cruders.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cruders.modelo.Game
import com.example.cruders.datos.Datos
import com.example.cruders.R
import androidx.compose.material.icons.filled.List
import androidx.compose.runtime.*
import androidx.compose.ui.text.style.TextOverflow


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen(
    onNavigateToCart: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onGameClick: (Int) -> Unit
) {
    // Variable para controlar si el menú está abierto o cerrado
    var expanded by remember { mutableStateOf(false) }
    // Variable para saber qué filtro eligió el usuario (por defecto es "Todo")
    var selectedFilter by remember { mutableStateOf("Todo") }

    // Aquí está la magia: filtramos la lista original dependiendo de lo que elija el usuario
    val games = Datos.gameList.filter { game ->
        when (selectedFilter) {
            "Físicos" -> game.category == "Físico"
            "Digitales" -> game.category == "Digital"
            "Ofertas" -> game.isOffer
            else -> true // Si es "Todo", mostramos todos
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.catalog_title)) },
                actions = {
                    // 1. EL MENÚ DESPLEGABLE (FILTRO)
                    Box {
                        IconButton(onClick = { expanded = true }) {
                            Icon(
                                imageVector = Icons.Filled.List,
                                contentDescription = "Filtrar catálogo"
                            )
                        }

                        // Opciones del menú
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Todo") },
                                onClick = { selectedFilter = "Todo"; expanded = false }
                            )
                            DropdownMenuItem(
                                text = { Text("Juegos Físicos") },
                                onClick = { selectedFilter = "Físicos"; expanded = false }
                            )
                            DropdownMenuItem(
                                text = { Text("Digitales") },
                                onClick = { selectedFilter = "Digitales"; expanded = false }
                            )
                            DropdownMenuItem(
                                text = { Text("Ofertas") },
                                onClick = { selectedFilter = "Ofertas"; expanded = false }
                            )
                        }
                    }

                    // 2. Botón de Perfil
                    IconButton(onClick = onNavigateToProfile) {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = "Ir al Perfil"
                        )
                    }

                    // 3. Botón del Carrito
                    IconButton(onClick = onNavigateToCart) {
                        Icon(
                            imageVector = Icons.Filled.ShoppingCart,
                            contentDescription = "Ir al carrito"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        // La cuadrícula de juegos (esta parte se queda casi igual, solo usa la lista filtrada)
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(games) { game ->
                GameCard(game = game, onClick = { onGameClick(game.id) })
            }
        }
    }
}

@Composable
fun GameCard(game: Game, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp) // Le damos un poquito más de altura
            .clickable { onClick() },
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // Esto hace que la imagen tome todo el espacio disponible arriba
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = game.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis // Pone "..." si el título es muy largo
                )
                Spacer(modifier = Modifier.height(4.dp))
                // Mostramos la categoría (Físico/Digital) en pequeño
                Text(
                    text = game.category,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$${game.price} MXN",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Preview
@Composable
private fun GameListScreenPreview(){

}