package com.example.spaceapps.ui.login

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch // <-- Import launch

@Composable
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }
    var passError by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope() // <-- Create a coroutine scope

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                isError = emailError,
                modifier = Modifier.fillMaxWidth()
            )

            if (emailError) Text("Email no válido")

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                isError = passError,
                modifier = Modifier.fillMaxWidth()
            )

            if (passError) Text("La contraseña no puede estar vacía")

            TextButton(onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://lasallefp.com/contactar/"))
                context.startActivity(intent)
            }) {
                Text("He olvidado mis datos de acceso")
            }

            Button(
                onClick = {
                    emailError = !email.contains("@")
                    passError = password.isEmpty()

                    if (!emailError && !passError) {
                        if (email == "admin@lasalle.es" && password == "admin1234") {
                            navController.navigate("rockets") {
                                popUpTo("login") { inclusive = true }
                            }
                        } else {
                            // Use the scope to launch a coroutine
                            scope.launch {
                                snackbarHostState.showSnackbar("Credenciales incorrectas")
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Iniciar sesión")
            }
        }
    }
}
