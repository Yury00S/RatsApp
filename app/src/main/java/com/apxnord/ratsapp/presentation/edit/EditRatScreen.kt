package com.apxnord.ratsapp.presentation.edit

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.apxnord.ratsapp.domain.model.Rat
import com.apxnord.ratsapp.ui.picker.rememberImagePicker
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditRatScreen(
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit,
    onDeleteSuccess: () -> Unit,
    viewModel: EditRatViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val events by viewModel.events.collectAsState()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val snackbarHostState = remember { SnackbarHostState() }
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableLongStateOf(uiState.birthDate) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.birthDate) {
        selectedDate = uiState.birthDate
    }

    // 📸 Выбор фото
    val launchPicker = rememberImagePicker { uri ->
        uri?.let {
            val fileName = "rat_${System.currentTimeMillis()}.jpg"
            val photoFile = File(context.filesDir, fileName)

            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(photoFile).use { output ->
                    input.copyTo(output)
                }
            }
            viewModel.onPhotoUriChanged(photoFile.absolutePath)
        }
    }

    // Обработка событий
    LaunchedEffect(events) {
        when (val event = events) {
            is EditRatEvent.Saved -> {
                onSaveSuccess()
                viewModel.onEventConsumed()
            }
            is EditRatEvent.Deleted -> {
                onDeleteSuccess()
                viewModel.onEventConsumed()
            }
            is EditRatEvent.Error -> {
                snackbarHostState.showSnackbar(event.message)
                viewModel.onEventConsumed()
            }
            null -> {}
        }
    }

    // Диалог подтверждения удаления
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Удалить питомца?") },
            text = { Text("Это действие нельзя отменить. Фотография также будет удалена.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteRat(uiState.ratId)
                        showDeleteDialog = false
                    },
                    enabled = !uiState.isDeleting
                ) {
                    if (uiState.isDeleting) {
                        CircularProgressIndicator(modifier = Modifier.size(16.dp))
                    } else {
                        Text("Удалить", color = MaterialTheme.colorScheme.error)
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Отмена")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Редактировать") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    // Кнопка удаления
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Удалить", tint = MaterialTheme.colorScheme.error)
                    }
                    // Кнопка сохранения
                    TextButton(
                        onClick = {
                            val rat = Rat(
                                id = uiState.ratId,
                                name = uiState.name,
                                birthDate = selectedDate,
                                weight = uiState.weight.toFloatOrNull() ?: 0f,
                                color = uiState.color,
                                description = uiState.description,
                                photoUri = uiState.photoUri
                            )
                            viewModel.saveRat(rat)
                        },
                        enabled = uiState.name.isNotBlank() && uiState.weight.isNotBlank() && !uiState.isSaving
                    ) {
                        if (uiState.isSaving) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        } else {
                            Text("Сохранить", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 📷 Фото
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { launchPicker() },
                    contentAlignment = Alignment.Center
                ) {
                    if (uiState.photoUri != null) {
                        AsyncImage(
                            model = uiState.photoUri,
                            contentDescription = "Фото питомца",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("📷", fontSize = 32.sp)
                            Text("Добавить фото", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    if (uiState.photoUri != null) {
                        Surface(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .size(24.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.errorContainer,
                            contentColor = MaterialTheme.colorScheme.onErrorContainer
                        ) {
                            Text(
                                "×",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { viewModel.onPhotoUriChanged(null) }
                                    .fillMaxSize(),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }

                // Поля ввода (аналогично AddRatScreen)
                OutlinedTextField(
                    value = uiState.name,
                    onValueChange = { viewModel.onNameChanged(it) },
                    label = { Text("Имя *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    isError = uiState.nameError != null,
                    supportingText = { uiState.nameError?.let { Text(it) } }
                )

                OutlinedTextField(
                    value = uiState.weight,
                    onValueChange = { viewModel.onWeightChanged(it) },
                    label = { Text("Вес (г) *") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    isError = uiState.weightError != null,
                    supportingText = { uiState.weightError?.let { Text(it) } }
                )

                OutlinedTextField(
                    value = uiState.color,
                    onValueChange = { viewModel.onColorChanged(it) },
                    label = { Text("Окрас") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = uiState.description,
                    onValueChange = { viewModel.onDescriptionChanged(it) },
                    label = { Text("Описание") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )

                // Дата рождения
                Text("Дата рождения", style = MaterialTheme.typography.labelLarge)
                val formattedDate = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                    .format(Date(selectedDate))
                OutlinedButton(
                    onClick = { showDatePicker = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(formattedDate)
                }

                if (showDatePicker) {
                    val calendar = Calendar.getInstance().apply { timeInMillis = selectedDate }
                    DatePickerDialog(
                        context,
                        { _, year, month, day ->
                            val newCal = Calendar.getInstance()
                            newCal.set(year, month, day)
                            selectedDate = newCal.timeInMillis
                            showDatePicker = false
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                    ).apply {
                        show()
                        setOnDismissListener { showDatePicker = false }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    )
}