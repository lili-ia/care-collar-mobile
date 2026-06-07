package com.example.carecollar_mobile.presentation.pet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.carecollar_mobile.domain.model.Species
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditPetScreen(
    petId: String? = null,
    initialName: String = "",
    initialWeightKg: String = "",
    initialBreed: String = "",
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: AddEditPetViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            if (event is AddEditPetEvent.Success) onSuccess()
        }
    }

    var name by rememberSaveable { mutableStateOf(initialName) }
    var weightKg by rememberSaveable { mutableStateOf(initialWeightKg) }
    var breed by rememberSaveable { mutableStateOf(initialBreed) }
    var dateOfBirth by rememberSaveable { mutableStateOf("") }
    var selectedSpecies by rememberSaveable { mutableStateOf(Species.Dog) }
    var speciesDropdownExpanded by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (petId == null) "Add Pet" else "Edit Pet") },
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
                .padding(16.dp)
                .imePadding()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it; viewModel.clearError() },
                label = { Text("Name *") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            ExposedDropdownMenuBox(
                expanded = speciesDropdownExpanded,
                onExpandedChange = { speciesDropdownExpanded = it },
            ) {
                OutlinedTextField(
                    value = selectedSpecies.name,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Species *") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = speciesDropdownExpanded) },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth(),
                )
                ExposedDropdownMenu(
                    expanded = speciesDropdownExpanded,
                    onDismissRequest = { speciesDropdownExpanded = false },
                ) {
                    listOf(Species.Dog, Species.Cat).forEach { species ->
                        DropdownMenuItem(
                            text = { Text(species.name) },
                            onClick = {
                                selectedSpecies = species
                                speciesDropdownExpanded = false
                            },
                        )
                    }
                }
            }

            OutlinedTextField(
                value = weightKg,
                onValueChange = { weightKg = it },
                label = { Text("Weight (kg) *") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = breed,
                onValueChange = { breed = it },
                label = { Text("Breed (optional)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            if (petId == null) {
                OutlinedTextField(
                    value = dateOfBirth,
                    onValueChange = { dateOfBirth = it },
                    label = { Text("Date of Birth (YYYY-MM-DD) *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            uiState.error?.let { error ->
                Text(text = error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    val weight = weightKg.toDoubleOrNull() ?: 0.0
                    if (petId == null) {
                        viewModel.createPet(
                            name = name.trim(),
                            species = selectedSpecies,
                            weightKg = weight,
                            breed = breed.trim().ifBlank { null },
                            dateOfBirth = "${dateOfBirth}T00:00:00Z",
                        )
                    } else {
                        viewModel.updatePet(
                            id = petId,
                            name = name.trim(),
                            weightKg = weight,
                            breed = breed.trim().ifBlank { null },
                        )
                    }
                },
                enabled = name.isNotBlank() && weightKg.isNotBlank() && !uiState.isLoading,
                modifier = Modifier.fillMaxWidth(),
            ) {
                if (uiState.isLoading) CircularProgressIndicator(modifier = Modifier.height(20.dp))
                else Text(if (petId == null) "Add Pet" else "Save")
            }
        }
    }
}
