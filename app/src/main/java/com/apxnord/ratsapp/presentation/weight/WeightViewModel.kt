package com.apxnord.ratsapp.presentation.weight

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apxnord.ratsapp.domain.model.WeightEntry
import com.apxnord.ratsapp.domain.usecase.AddWeightEntryUseCase
import com.apxnord.ratsapp.domain.usecase.GetWeightHistoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeightViewModel @Inject constructor(
    private val getWeightHistory: GetWeightHistoryUseCase,
    private val addWeightEntry: AddWeightEntryUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeightUiState())
    val uiState: StateFlow<WeightUiState> = _uiState.asStateFlow()

    private val _events = MutableStateFlow<WeightEvent?>(null)
    val events: StateFlow<WeightEvent?> = _events.asStateFlow()

    fun onEventConsumed() {
        _events.value = null
    }

    // Загрузка истории для конкретного питомца
    fun loadHistory(ratId: Int) {
        viewModelScope.launch {
            getWeightHistory(ratId).collect { entries ->
                _uiState.update { it.copy(entries = entries, isLoading = false) }
            }
        }
    }

    // Добавление новой записи
    fun addEntry(ratId: Int, weight: Float, date: Long, notes: String?) {
        viewModelScope.launch {
            val entry = WeightEntry(
                id = 0,
                ratId = ratId,
                weight = weight,
                date = date,
                notes = notes
            )
            val result = addWeightEntry(entry)

            _events.value = when {
                result.isSuccess -> WeightEvent.EntryAdded
                else -> WeightEvent.Error(result.exceptionOrNull()?.message ?: "Ошибка")
            }
        }
    }

    // Удаление записи
    fun deleteEntry(entry: WeightEntry) {
        viewModelScope.launch {
            // TODO: реализовать UseCase для удаления
        }
    }
}

sealed class WeightEvent {
    object EntryAdded : WeightEvent()
    data class Error(val message: String) : WeightEvent()
}

data class WeightUiState(
    val ratId: Int = 0,
    val entries: List<WeightEntry> = emptyList(),
    val isLoading: Boolean = true,
    val isSaving: Boolean = false
)