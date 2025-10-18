package com.example.practica1moviles22101780.ui.theme

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityLogScreen(navController: NavController) {
    var activityType by remember { mutableStateOf("Correr") }
    var duration by remember { mutableStateOf("") }
    var intensity by remember { mutableStateOf("Media") }
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    val activities = listOf("Correr", "Caminar", "Nadar", "Ciclismo", "Yoga")

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Registro de Actividad Física",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Dropdown para seleccionar el tipo de actividad
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    value = activityType,
                    onValueChange = {},
                    label = { Text("Tipo de actividad") },
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    activities.forEach { activity ->
                        DropdownMenuItem(
                            text = { Text(activity) },
                            onClick = {
                                activityType = activity
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Campo para la duración con teclado numérico
            OutlinedTextField(
                value = duration,
                onValueChange = { duration = it },
                label = { Text("Duración (en minutos)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Selección de intensidad con RadioButtons
            Text("Intensidad", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf("Baja", "Media", "Alta").forEach { intensityOption ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = intensity == intensityOption,
                            onClick = { intensity = intensityOption }
                        )
                        Text(intensityOption)
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))

            Button(onClick = {
                // Validación de campos
                val durationValue = duration.toIntOrNull()
                if (duration.isBlank() || durationValue == null || durationValue <= 0) {
                    val message = when {
                        duration.isBlank() -> "Todos los campos son obligatorios"
                        else -> "La duración debe ser un entero positivo"
                    }
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    return@Button
                }

                // Tabla de calorías por minuto según la actividad
                val caloriesPerMinute = when (activityType) {
                    "Correr" -> 10
                    "Caminar" -> 5
                    "Nadar" -> 8
                    "Ciclismo" -> 7
                    "Yoga" -> 4
                    else -> 0
                }

                // Factor de intensidad
                val intensityFactor = when (intensity) {
                    "Baja" -> 0.8
                    "Media" -> 1.0
                    "Alta" -> 1.2
                    else -> 1.0
                }

                // Cálculo final: calorías = caloríasPorMinuto * duración * factorIntensidad
                val caloriesBurned = caloriesPerMinute * durationValue * intensityFactor
                Toast.makeText(
                    context,
                    "Calorías quemadas: %.2f".format(caloriesBurned),
                    Toast.LENGTH_LONG
                ).show()
            }) {
                Text("Calcular Calorías")
            }

            Spacer(modifier = Modifier.weight(1f))
            Button(onClick = { navController.popBackStack() }) {
                Text("Volver al Menú Principal")
            }
        }
    }
}
