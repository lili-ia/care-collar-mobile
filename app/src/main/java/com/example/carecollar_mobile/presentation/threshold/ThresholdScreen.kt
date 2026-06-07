package com.example.carecollar_mobile.presentation.threshold

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.carecollar_mobile.domain.model.HealthThreshold
import com.example.carecollar_mobile.domain.model.MetricType
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThresholdScreen(
    petId: String,
    onBack: () -> Unit,
    viewModel: ThresholdViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var thresholdName by rememberSaveable { mutableStateOf("") }
    var selectedMetric by rememberSaveable { mutableStateOf(MetricType.HeartRate) }
    var metricDropdownExpanded by rememberSaveable { mutableStateOf(false) }
    var minValue by rememberSaveable { mutableStateOf("") }
    var maxValue by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(petId) { viewModel.loadThresholds(petId) }
    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            if (event is ThresholdEvent.Created) {
                thresholdName = ""; minValue = ""; maxValue = ""
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Alert Thresholds") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("New Threshold", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = thresholdName,
                onValueChange = { thresholdName = it },
                label = { Text("Name *") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            ExposedDropdownMenuBox(
                expanded = metricDropdownExpanded,
                onExpandedChange = { metricDropdownExpanded = it },
            ) {
                OutlinedTextField(
                    value = selectedMetric.name,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Metric *") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = metricDropdownExpanded) },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth(),
                )
                ExposedDropdownMenu(
                    expanded = metricDropdownExpanded,
                    onDismissRequest = { metricDropdownExpanded = false },
                ) {
                    listOf(MetricType.HeartRate, MetricType.Temperature).forEach { metric ->
                        DropdownMenuItem(
                            text = { Text(metric.name) },
                            onClick = { selectedMetric = metric; metricDropdownExpanded = false },
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = minValue,
                    onValueChange = { minValue = it },
                    label = { Text("Min") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f),
                )
                OutlinedTextField(
                    value = maxValue,
                    onValueChange = { maxValue = it },
                    label = { Text("Max") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f),
                )
            }

            uiState.error?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall) }

            Button(
                onClick = {
                    viewModel.createThreshold(
                        petId = petId,
                        metricType = selectedMetric,
                        minValue = minValue.toDoubleOrNull(),
                        maxValue = maxValue.toDoubleOrNull(),
                        name = thresholdName.trim(),
                    )
                },
                enabled = thresholdName.isNotBlank() && !uiState.isLoading,
                modifier = Modifier.fillMaxWidth(),
            ) {
                if (uiState.isLoading) CircularProgressIndicator(modifier = Modifier.height(20.dp))
                else Text("Add Threshold")
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text("Existing Thresholds", style = MaterialTheme.typography.titleMedium)

            Box(modifier = Modifier.weight(1f)) {
                when {
                    uiState.isLoading && uiState.thresholds.isEmpty() ->
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    uiState.thresholds.isEmpty() ->
                        Text("No thresholds yet.", modifier = Modifier.align(Alignment.Center))
                    else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(uiState.thresholds, key = { it.id }) { threshold ->
                            ThresholdItem(
                                threshold = threshold,
                                onDelete = { viewModel.deleteThreshold(threshold.id, petId) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ThresholdItem(threshold: HealthThreshold, onDelete: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(threshold.thresholdName, style = MaterialTheme.typography.titleSmall)
                val range = buildString {
                    append(threshold.metricType.name)
                    threshold.minValue?.let { append(" min: $it") }
                    threshold.maxValue?.let { append(" max: $it") }
                }
                Text(range, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete threshold")
            }
        }
    }
}
