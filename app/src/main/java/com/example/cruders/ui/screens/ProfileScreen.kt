package com.example.cruders.ui.screens

import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.cruders.R
import com.example.cruders.viewmodel.UserViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onNavigateBack: () -> Unit,
    onLogout: () -> Unit,
    userViewModel: UserViewModel = viewModel()
) {
    val context = LocalContext.current
    val userEntity by userViewModel.user.collectAsState()

    var name by remember(userEntity) { mutableStateOf(userEntity?.name ?: "Jugador Invitado") }
    var email by remember(userEntity) { mutableStateOf(userEntity?.email ?: "invitado@cruders.com") }

    // Esta es la ruta de la foto ya guardada en la base de datos
    val savedImagePath = userEntity?.imageUri

    // Estas variables son SOLO para cuando estás eligiendo una foto nueva
    var newImageUri by remember { mutableStateOf<Uri?>(null) }
    var newImageBitmap by remember { mutableStateOf<Bitmap?>(null) }

    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        newImageUri = uri
        newImageBitmap = null
    }

    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->
        newImageBitmap = bitmap
        newImageUri = null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.profile_title)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Regresar") }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(120.dp).clip(CircleShape),
                contentAlignment = Alignment.Center
            ) {
                // 1. Priorizamos mostrar la foto que acaba de tomar con la cámara
                if (newImageBitmap != null) {
                    Image(bitmap = newImageBitmap!!.asImageBitmap(), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
                // 2. Si no hay cámara, mostramos la que acaba de elegir de galería
                else if (newImageUri != null) {
                    AsyncImage(model = newImageUri, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
                // 3. Si no ha elegido nada nuevo, mostramos la que está guardada en la base de datos
                else if (savedImagePath != null) {
                    AsyncImage(model = savedImagePath, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
                // 4. Si la base de datos está vacía, mostramos el icono por defecto
                else {
                    Icon(imageVector = Icons.Filled.Person, contentDescription = null, modifier = Modifier.fillMaxSize(), tint = MaterialTheme.colorScheme.primary)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedButton(onClick = { cameraLauncher.launch(null) }) { Text("Cámara") }
                OutlinedButton(onClick = { galleryLauncher.launch("image/*") }) { Text("Galería") }
            }

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text(stringResource(id = R.string.name_label)) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text(stringResource(id = R.string.email_label)) }, modifier = Modifier.fillMaxWidth(), singleLine = true)

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = {
                    val currentPassword = userEntity?.password ?: ""

                    userViewModel.saveUserProfile(name, email, currentPassword, newImageUri, newImageBitmap)

                    android.widget.Toast.makeText(context, "Perfil guardado correctamente", android.widget.Toast.LENGTH_SHORT).show()
                    onNavigateBack()
                },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text(text = stringResource(id = R.string.save_changes))
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
            ) {
                Text(text = stringResource(id = R.string.btn_logout))
            }
            val gameCodes by userViewModel.gameCodes.collectAsState()

            if (gameCodes.isNotEmpty()) {
                Spacer(modifier = Modifier.height(32.dp))
                Text(
                    text = "Mis Códigos Digitales",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))

                gameCodes.forEach { codeEntry ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(text = codeEntry.gameTitle, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(
                                text = "CÓDIGO: ${codeEntry.code}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }
        }
    }
}