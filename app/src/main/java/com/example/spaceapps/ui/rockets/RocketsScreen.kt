package com.example.spaceapps.ui.rockets

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter

@Composable
fun RocketsScreen(navController: NavController) {

    var search by remember { mutableStateOf("") }
    var onlyActive by remember { mutableStateOf(false) }

    // SIMPLIFICADO: lista mock para que compile
    val rockets = listOf("Falcon 9", "Falcon Heavy", "Starship")

    Column(Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Buscar") },
            modifier = Modifier.fillMaxWidth()
        )

        Row {
            Checkbox(checked = onlyActive, onCheckedChange = { onlyActive = it })
            Text("Mostrar solo activos")
        }

        Button(onClick = {
            navController.navigate("login") {
                popUpTo("rockets") { inclusive = true }
            }
        }) {
            Text("Cerrar sesión")
        }

        LazyColumn {
            items(rockets) {
                Text(
                    it,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("detail/$it") }
                        .padding(16.dp)
                )
            }
        }
    }
}
