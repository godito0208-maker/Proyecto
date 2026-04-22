package com.example.cruders.viewmodel

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cruders.database.AppDatabase
import com.example.cruders.database.GameCodeEntity
import com.example.cruders.database.UserEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream

class UserViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val userDao = database.userDao()
    private val gameCodeDao = database.gameCodeDao()


    private val _user = MutableStateFlow<UserEntity?>(null)
    val user: StateFlow<UserEntity?> = _user.asStateFlow()

    init {
        viewModelScope.launch {
            userDao.getUser().collect {
                _user.value = it
            }
        }
    }


    private fun saveImageToInternalStorage(uri: Uri?, bitmap: Bitmap?): String? {
        val context = getApplication<Application>().applicationContext
        val file = File(context.filesDir, "profile_picture.jpg")

        try {
            if (bitmap != null) {
                FileOutputStream(file).use { out ->
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out)
                }
                return file.absolutePath
            } else if (uri != null) {
                context.contentResolver.openInputStream(uri)?.use { input ->
                    FileOutputStream(file).use { out ->
                        input.copyTo(out)
                    }
                }
                return file.absolutePath
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

    fun saveUserProfile(name: String, email: String, pass: String, uri: Uri?, bitmap: Bitmap?) {
        viewModelScope.launch {
            var finalImagePath = _user.value?.imageUri
            if (uri != null || bitmap != null) {
                finalImagePath = saveImageToInternalStorage(uri, bitmap)
            }
            val newUser = UserEntity(id = 1, name = name, email = email, password = pass, imageUri = finalImagePath)
            userDao.saveUser(newUser)
        }
    }
    // Dentro de UserViewModel.kt

    private val _gameCodes = MutableStateFlow<List<GameCodeEntity>>(emptyList())
    val gameCodes: StateFlow<List<GameCodeEntity>> = _gameCodes.asStateFlow()

    init {
        viewModelScope.launch {
            gameCodeDao.getAllCodes().collect { _gameCodes.value = it }
        }
    }

    // Función para generar y guardar el código
    fun generateAndSaveCode(gameTitle: String) {
        viewModelScope.launch {
            // Genera un código aleatorio de 12 caracteres (letras y números)
            val chars = ('A'..'Z') + ('0'..'9')
            val randomCode = (1..12).map { chars.random() }.joinToString("")

            val newCode = GameCodeEntity(gameTitle = gameTitle, code = randomCode)
            gameCodeDao.insertCode(newCode)
        }
    }
}