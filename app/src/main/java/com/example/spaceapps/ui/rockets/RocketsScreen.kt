package com.example.spaceapps.ui.rockets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.spaceapps.SpaceAppsApplication
import com.example.spaceapps.ui.viewmodel.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RocketsScreen(navController: NavController) {

    val context = LocalContext.current
    val appContainer = (context.applicationContext as SpaceAppsApplication).container

    val viewModel: RocketsViewModel = viewModel(
        factory = ViewModelFactory(appContainer)
    )

    val state by viewModel.state.collectAsState()

    var search by remember { mutableStateOf("") }
    var onlyActive by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadRockets()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cohetes SpaceX") },
                actions = {
                    TextButton(onClick = {
                        navController.navigate("login") {
                            popUpTo("rockets") { inclusive = true }
                        }
                    }) { Text("Cerrar sesión") }
                }
            )
        }
    ) { padding ->

        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                label = { Text("Buscar") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(onlyActive, onCheckedChange = { onlyActive = it })
                Text("Mostrar solo activos")
            }

            when (val currentState = state) { // Use a stable variable for the state
                is RocketsUiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                is RocketsUiState.Empty -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Sin resultados")
                    }
                }

                is RocketsUiState.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(currentState.message)
                        Button(onClick = { viewModel.loadRockets() }) {
                            Text("Reintentar")
                        }
                    }
                }

                is RocketsUiState.Success -> {
                    val rockets = currentState.rockets
                        .filter {
                            it.name.contains(search, true) &&
                                    (!onlyActive || it.active)
                        }

                    LazyColumn(modifier = Modifier.padding(top = 8.dp)) {
                        items(rockets) { rocket ->
                            Text(
                                rocket.name,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        navController.navigate("detail/${rocket.id}")
                                    }
                                    .padding(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
