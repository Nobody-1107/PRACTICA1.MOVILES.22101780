package com.example.practica1moviles22101780.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import java.text.NumberFormat
import java.util.Locale

// Data class para representar un auto
data class Car(
    val brand: String,
    val model: String,
    val price: Double,
    val imageUrl: String
)

// Lista de datos de ejemplo (mock data)
val carList = listOf(
    Car("Ferrari", "SF90 Stradale", 507000.0, "https://www.elcarrocolombiano.com/wp-content/uploads/2022/10/10102022-PORTADA-Ferrari-SF90-Spider-por-novitec-min.jpg"),
    Car("Lamborghini", "Aventador SVJ", 517770.0, "https://www.lamborghini.com/sites/it-en/files/DAM/lamborghini/facelift_2019/model_detail/aventador/s/2021/restyle_03_05/aven_s_s_02_m.jpg"),
    Car("Porsche", "911 GT3 RS", 241300.0, "https://images-porsche.imgix.net/-/media/6BF9339BD82C46719C7623C3BE74A47A_81BB939B72E7497A98A271568E884169_taycan?w=1759&q=85&auto=format"),
    Car("Bugatti", "Chiron", 3300000.0, "https://cdn.motor1.com/images/mgl/VzMq0z/s3/bugatti-chiron-1500.jpg"),
    Car("McLaren", "720S", 300000.0, "https://d1gl66oyi6i593.cloudfront.net/wp-content/uploads/2022/12/subasta-mclaren-senna-lm-2020.jpg.jpg")
)


@Composable
fun CarCatalogScreen(navController: NavController) {
    val totalCost = carList.sumOf { it.price }
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Catálogo de Autos Deportivos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(carList) { car ->
                CarCard(car = car)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Costo Total: ${currencyFormat.format(totalCost)}",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.End)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Regresar al Menú")
        }
    }
}

@Composable
fun CarCard(car: Car) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(car.imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = "Imagen de ${car.brand} ${car.model}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = car.brand,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = car.model,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Text(
                    text = currencyFormat.format(car.price),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
