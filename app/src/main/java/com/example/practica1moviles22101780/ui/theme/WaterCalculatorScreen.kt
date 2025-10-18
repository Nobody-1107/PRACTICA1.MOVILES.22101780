package com.example.practica1moviles22101780.ui.theme

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun WaterCalculatorScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Masculino") }
    var result by remember { mutableStateOf("") }
    val context = LocalContext.current

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Calculadora de Consumo de Agua", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre de la persona") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = weight,
                onValueChange = { weight = it },
                label = { Text("Peso corporal (en kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Género:")
                RadioButton(selected = gender == "Masculino", onClick = { gender = "Masculino" })
                Text("Masculino")
                RadioButton(selected = gender == "Femenino", onClick = { gender = "Femenino" })
                Text("Femenino")
                RadioButton(selected = gender == "Sin especificar", onClick = { gender = "Sin especificar" })
                Text("Sin especificar")
            }
            Spacer(modifier = Modifier.height(32.dp))

            Button(onClick = {
                if (name.isBlank() || weight.isBlank()) {
                    Toast.makeText(context, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val weightValue = weight.toDoubleOrNull()
                if (weightValue == null || weightValue !in 5.0..200.0) {
                    Toast.makeText(context, "El peso debe estar entre 5 y 200 kg", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val genderFactor = when (gender) {
                    "Masculino" -> 1.02
                    "Femenino" -> 1.01
                    else -> 1.00
                }

                val liters = weightValue * 0.035 * genderFactor
                result = "$name debe beber aproximadamente %.2f litros de agua al día".format(liters)

            }) {
                Text("Calcular")
            }

            if (result.isNotBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = result, style = MaterialTheme.typography.bodyLarge)
            }

            Spacer(modifier = Modifier.weight(1f))
            Button(onClick = { navController.popBackStack() }) {
                Text("Volver al Menú Principal")
            }
        }
    }
}