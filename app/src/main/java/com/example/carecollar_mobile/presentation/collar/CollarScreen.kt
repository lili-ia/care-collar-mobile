package com.example.carecollar_mobile.presentation.collar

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.carecollar_mobile.domain.model.CollarDevice
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollarScreen(
    petId: String,
    onBack: () -> Unit,
    viewModel: CollarViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var serialNumber by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(petId) { viewModel.loadCollars(petId) }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            if (event is CollarEvent.BindSuccess) serialNumber = ""
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Collar Management") },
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Bind Collar by Serial Number", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = serialNumber,
                onValueChange = { serialNumber = it },
                label = { Text("Serial Number") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            uiState.error?.let { error ->
                Text(text = error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            Button(
                onClick = { viewModel.bindCollar(petId, serialNumber.trim()) },
                enabled = serialNumber.isNotBlank() && !uiState.isLoading,
                modifier = Modifier.fillMaxWidth(),
            ) {
                if (uiState.isLoading) CircularProgressIndicator(modifier = Modifier.height(20.dp))
                else Text("Bind Collar")
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text("Bound Collars", style = MaterialTheme.typography.titleMedium)

            Box(modifier = Modifier.weight(1f)) {
                when {
                    uiState.isLoading && uiState.collars.isEmpty() ->
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    uiState.collars.isEmpty() ->
                        Text("No collars bound yet.", modifier = Modifier.align(Alignment.Center))
                    else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(uiState.collars, key = { it.id }) { CollarItem(it) }
                    }
                }
            }
        }
    }
}

@Composable
private fun CollarItem(collar: CollarDevice) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(collar.serialNumber, style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Battery: ${"%.0f".format(collar.batteryLevel)}%", style = MaterialTheme.typography.bodySmall)
                collar.lastConnection?.let {
                    Text("Last seen: ${it.take(10)}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
