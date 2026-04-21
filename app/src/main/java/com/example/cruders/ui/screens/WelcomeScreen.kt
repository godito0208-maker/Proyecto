package com.example.cruders.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cruders.R

@Composable
fun WelcomeScreen(onNavigate: () -> Unit) {
    // El Box nos permite encimar elementos
    Box(modifier = Modifier.fillMaxSize()) {

        // CAPA 1: La imagen de fondo
        Image(
            painter = painterResource(id = R.drawable.captura_de_pantalla_2026_02_25_115914), // Cambia "dark" por tu imagen favorita
            contentDescription = "Fondo de Bienvenida",
            contentScale = ContentScale.Crop, // Esto hace que la imagen se estire sin deformarse
            modifier = Modifier.fillMaxSize()
        )

        // CAPA 2: Un filtro oscuro semitransparente (70% de opacidad)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.7f))
        )

        // CAPA 3: Tu contenido original (Textos y Botón)
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_pdf),
                contentDescription = stringResource(id = R.string.logo_description),
                modifier = Modifier.size(180.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(id = R.string.welcome_title),
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(id = R.string.welcome_subtitle),
                fontSize = 16.sp,
                color = Color.White // Forzamos el blanco para que resalte
            )
            Spacer(modifier = Modifier.height(48.dp))
            Button(
                onClick = onNavigate,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(50.dp)
            ) {
                Text(text = stringResource(id = R.string.btn_enter_catalog), fontSize = 18.sp)
            }
        }
    }
}

