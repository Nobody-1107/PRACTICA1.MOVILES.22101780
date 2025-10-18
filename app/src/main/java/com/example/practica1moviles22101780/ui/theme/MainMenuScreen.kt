package com.example.practica1moviles22101780.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun MainMenuScreen(navController: NavController) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Menú Principal", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = { navController.navigate("waterCalculator") }) {
                Text(text = "Calculadora de consumo de agua")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate("activityLog") }) {
                Text(text = "Registro de actividad física")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.navigate("carCatalog") }) {
                Text(text = "Catálogo de autos deportivos")
            }
        }
    }
}