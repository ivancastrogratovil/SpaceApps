package com.example.spaceapps.ui.detail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(id: String) {

    val context = LocalContext.current

    Column(Modifier.padding(16.dp)) {
        Text(id, style = MaterialTheme.typography.headlineMedium)
        Text("País: USA")
        Text("Primer vuelo: 2010")
        Text("Éxito: 98%")
        Text("Coste lanzamiento: 50M$")

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wikipedia.org"))
            context.startActivity(intent)
        }) {
            Text("Más info (Wikipedia)")
        }
    }
}
