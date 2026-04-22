package com.example.cruders.ui.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cruders.datos.CartItem
import com.example.cruders.datos.Datos
import com.example.cruders.modelo.Game
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cruders.viewmodel.CartViewModel
import com.example.cruders.database.CartEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(
    game: Game,
    onNavigateBack: () -> Unit,
    cartViewModel: CartViewModel = viewModel()
) {
    val context = LocalContext.current

    // Variables para guardar lo que elija el usuario
    var selectedFormat by remember { mutableStateOf(game.category) }
    var selectedPlatform by remember { mutableStateOf("PS5") }
    val precioFinal = if (selectedFormat == "Digital") game.price - 150.0 else game.price

    val platforms = listOf("PS5", "Xbox Series X", "Switch", "PC")
    val formats = listOf("Físico", "Digital")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(game.title) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = MaterialTheme.colorScheme.background) {
                Button(
                    onClick = {

                        val nuevoItem = CartEntity(
                            gameId = game.id,
                            title = game.title,
                            imageRes = game.imageRes,
                            format = selectedFormat,
                            platform = selectedPlatform,
                            finalPrice = precioFinal
                        )
                        cartViewModel.addToCart(nuevoItem)

                        android.widget.Toast.makeText(context, "${game.title} ($selectedPlatform) agregado", android.widget.Toast.LENGTH_SHORT).show()
                        onNavigateBack()
                    },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(50.dp)
                ) {
                    Icon(Icons.Filled.ShoppingCart, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))


                    Text("Agregar al carrito - $${precioFinal} MXN", fontSize = 18.sp)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // Imagen gigante del juego
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )

            Column(modifier = Modifier.padding(16.dp)) {
                // Título y Precio
                Text(
                    text = game.title,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "$${precioFinal} MXN",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))

                // SECCIÓN: FORMATO
                Text("Formato", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    formats.forEach { format ->
                        if (selectedFormat == format) {
                            Button(onClick = { selectedFormat = format }) { Text(format) }
                        } else {
                            OutlinedButton(onClick = { selectedFormat = format }) { Text(format) }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // SECCIÓN: PLATAFORMA
                Text("Plataforma", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                @OptIn(ExperimentalLayoutApi::class)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    platforms.forEach { platform ->
                        if (selectedPlatform == platform) {
                            Button(onClick = { selectedPlatform = platform }) { Text(platform) }
                        } else {
                            OutlinedButton(onClick = { selectedPlatform = platform }) { Text(platform) }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Sinopsis genérica
                Text("Sinopsis", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Prepárate para la aventura definitiva. Explora mundos increíbles, enfréntate a enemigos desafiantes y descubre la historia detrás de este gran título. ¡Elige tu plataforma y únete a la acción!",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}