package com.example.carecollar_mobile.presentation.pet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.carecollar_mobile.domain.model.LatestHealth
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetDetailScreen(
    petId: String,
    onBack: () -> Unit,
    onEdit: (String) -> Unit,
    onCollars: (String) -> Unit,
    onThresholds: (String) -> Unit,
    onHealth: (String) -> Unit,
    onMap: (String) -> Unit,
    viewModel: PetDetailViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(petId) { viewModel.load(petId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.pet?.name ?: "Pet") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onEdit(petId) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit")
                    }
                },
            )
        },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            when {
                uiState.isLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                uiState.error != null -> Text(
                    text = uiState.error!!,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center).padding(16.dp),
                )
                uiState.pet != null -> Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    val pet = uiState.pet!!

                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            InfoRow("Species", pet.species.name)
                            InfoRow("Weight", "${pet.weightKg} kg")
                            pet.breed?.let { InfoRow("Breed", it) }
                            InfoRow("Date of birth", pet.dateOfBirth.take(10))
                        }
                    }

                    uiState.latestHealth?.let { HealthCard(it) }

                    Spacer(modifier = Modifier.height(4.dp))

                    val collarId = uiState.collars.firstOrNull()?.id

                    if (collarId != null) {
                        Button(
                            onClick = { onHealth(collarId) },
                            modifier = Modifier.fillMaxWidth(),
                        ) { Text("Health History") }

                        Button(
                            onClick = { onMap(collarId) },
                            modifier = Modifier.fillMaxWidth(),
                        ) { Text("Location") }
                    }

                    OutlinedButton(
                        onClick = { onCollars(petId) },
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Manage Collar (${uiState.collars.size})") }

                    OutlinedButton(
                        onClick = { onThresholds(petId) },
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text("Alert Thresholds") }
                }
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = label, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
        Text(text = value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun HealthCard(health: LatestHealth) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Latest Readings", style = MaterialTheme.typography.titleSmall)
            InfoRow("Heart Rate", "${health.heartRateBPM.toInt()} bpm")
            InfoRow("Temperature", "${"%.1f".format(health.temperatureCelsius)} °C")
            health.activityIndex?.let { InfoRow("Activity", "${"%.2f".format(it)}") }
            InfoRow("GPS", "${"%.5f".format(health.gpsLatitude)}, ${"%.5f".format(health.gpsLongitude)}")
            InfoRow("Time (UTC)", health.time.take(19).replace("T", " "))
        }
    }
}
