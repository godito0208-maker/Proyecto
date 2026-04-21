package com.example.cruders.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// 1. ARMAMOS EL ESQUEMA DE COLORES USANDO TUS VARIABLES DE Color.kt
private val CrudersColorScheme = darkColorScheme(
    primary = CrudersPrimary,
    secondary = CrudersSecondary,
    background = CrudersBackground,
    surface = CrudersSurface,
    onPrimary = TextWhite,
    onBackground = TextWhite,
    onSurface = TextWhite
)

@Composable
fun CrudersTheme(
    // Por ahora, forzaremos el tema oscuro porque es una app de juegos
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = CrudersColorScheme

    // Esto pinta la barra superior de tu celular (donde está la batería) con tu color primario
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    // 2. ¡EL ENLACE FINAL!
    // MaterialTheme agrupa todo y se lo pasa a tus pantallas
    MaterialTheme(
        colorScheme = colorScheme, // Toma los colores de arriba
        typography = Typography,   // IMPORTA TU Type.kt
        content = content          // Pinta tus pantallas
    )
}
