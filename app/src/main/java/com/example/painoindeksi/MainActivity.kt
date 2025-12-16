package com.example.painoindeksi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.painoindeksi.ui.theme.PainoIndeksiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PainoIndeksiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BmiScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BmiScreen(
    modifier: Modifier = Modifier,
    bmiViewModel: BmiViewModel = viewModel()
) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        OutlinedTextField(
            value = bmiViewModel.height,
            onValueChange = { bmiViewModel.height = it },
            label = { Text("Pituus (m)") },
            singleLine = true
        )

        OutlinedTextField(
            value = bmiViewModel.weight,
            onValueChange = { bmiViewModel.weight = it },
            label = { Text("Paino (kg)") },
            singleLine = true
        )

        Text(
            text = "BMI: %.2f".format(bmiViewModel.bmi),
            style = MaterialTheme.typography.headlineMedium
        )
    }
}
