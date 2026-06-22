// файл: presentation/treatment/TreatmentScreen.kt

package com.apxnord.ratsapp.presentation.treatment

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.apxnord.ratsapp.domain.model.Medication
import com.apxnord.ratsapp.domain.model.MedicationCategory

// файл: presentation/treatment/TreatmentScreen.kt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TreatmentScreen(
    ratId: Int,
    petWeight: Float,
    onBackClick: () -> Unit,
    viewModel: TreatmentViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var showCategoryFilter by remember { mutableStateOf(false) }
    var showCreateDialog by remember { mutableStateOf(false) }

    LaunchedEffect(ratId) {
        viewModel.loadMedications()
        viewModel.loadPrescriptions(ratId)
    }

    LaunchedEffect(searchQuery, uiState.categoryFilter) {
        viewModel.searchMedications(searchQuery, uiState.categoryFilter)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("💊 Лечение") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    // Фильтр по категории
                    IconButton(onClick = { showCategoryFilter = !showCategoryFilter }) {
                        Icon(Icons.Default.FilterList, contentDescription = "Фильтр")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showCreateDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Новое лечение")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 📋 Текущие активные назначения
            if (uiState.activePrescriptions.isNotEmpty()) {
                item {
                    Text(
                        "Активные назначения",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(uiState.activePrescriptions) { prescription ->
                    ActivePrescriptionCard(
                        prescription = prescription,
                        onEdit = { /* открыть диалог редактирования */ },
                        onStop = { viewModel.stopPrescription(prescription.id) },
                        onDelete = { viewModel.deletePrescription(prescription.id) }
                    )
                }
            }

            // 🔍 Поиск + фильтр
            item {
                TreatmentSearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    categories = MedicationCategory.values().map { it.displayName },
                    selectedCategory = uiState.categoryFilter,
                    onCategoryChange = { viewModel.searchMedications(searchQuery, it) },
                    showCategoryDropdown = showCategoryFilter,
                    onToggleCategory = { showCategoryFilter = !showCategoryFilter }
                )
            }

            // 📊 Список лекарств (только при поиске)
            if (searchQuery.isNotBlank() && uiState.medications.isNotEmpty()) {
                items(uiState.medications) { medication ->
                    MedicationSearchItem(
                        medication = medication,
                        petWeight = petWeight,
                        onClick = {
                            viewModel.calculateDosage(petWeight, medication)
                            viewModel.searchMedications("", null)  // Скрыть список после выбора
                            searchQuery = ""
                        }
                    )
                }
            }

            // 🧮 Результат расчёта дозы
            uiState.currentDosageResult?.let { result ->
                item {
                    DosageResultCard(
                        result = result,
                        onConfirm = { showCreateDialog = true },  // Переход к созданию назначения
                        onClear = { viewModel.clearDosageResult() }
                    )
                }
            }

            // 💡 Подсказка, если поиск пустой
            if (searchQuery.isBlank() && uiState.medications.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "🔍 Введите название лекарства для поиска",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }

    // Диалог создания нового назначения
    if (showCreateDialog) {
        CreatePrescriptionDialog(
            medication = uiState.selectedMedication,
            petWeight = petWeight,
            onConfirm = { startDate, endDate, note ->
                uiState.selectedMedication?.let { med ->
                    viewModel.createPrescription(ratId, med, startDate, endDate, note, petWeight)
                }
                showCreateDialog = false
            },
            onDismiss = { showCreateDialog = false }
        )
    }
}

@Composable
fun CreatePrescriptionDialog(
    medication: Medication?,
    petWeight: Float,
    onConfirm: (Long, Long, String?) -> Unit,
    onDismiss: () -> Unit
) {
    // Заглушка: пока просто диалог с кнопкой "ОК"
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новое назначение") },
        text = { Text("Функция в разработке") },
        confirmButton = {
            TextButton(onClick = {
                // Передаём тестовые значения (сегодня + 7 дней)
                val now = System.currentTimeMillis()
                onConfirm(now, now + 7 * 24 * 60 * 60 * 1000, null)
            }) { Text("Создать") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Отмена") }
        }
    )
}

@Composable
fun MedicationSearchItem(medication: Medication, petWeight: Float, onClick: () -> Unit) {
    // Простая карточка для отображения найденного лекарства
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(medication.name, style = MaterialTheme.typography.titleSmall)
            Text(medication.notes ?: "", style = MaterialTheme.typography.bodySmall)
        }
    }
}

