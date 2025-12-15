package com.example.spaceapps.ui.detail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.spaceapps.SpaceAppsApplication
import com.example.spaceapps.ui.viewmodel.ViewModelFactory

@Composable
fun DetailScreen(id: String) {

    val context = LocalContext.current
    val appContainer = (context.applicationContext as SpaceAppsApplication).container

    val viewModel: DetailViewModel = viewModel(
        factory = ViewModelFactory(appContainer)
    )

    LaunchedEffect(id) {
        viewModel.load(id)
    }

    val rocket = viewModel.rocket

    if (rocket == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {
            AsyncImage(
                model = rocket.image ?: "",
                contentDescription = "Fotografía del cohete ${rocket.name}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                rocket.name,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("País de origen: ${rocket.country}")
            Text("Primer vuelo: ${rocket.firstFlight}")
            Text("Porcentaje de éxito: ${rocket.successRate}%")
            Text("Número de etapas: ${rocket.stages}")
            Text("Coste por lanzamiento: ${rocket.cost} $")

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                rocket.description,
                style = MaterialTheme.typography.bodyMedium
            )

            rocket.wikipedia?.let { url ->
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = {
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        )
                    }
                ) {
                    Text("Más info (Wikipedia)")
                }
            }
        }
    }
}
