package com.apxnord.ratsapp.presentation.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apxnord.ratsapp.domain.model.Rat
import com.apxnord.ratsapp.domain.usecase.AddRatUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddRatViewModel @Inject constructor(
    private val addRatUseCase: AddRatUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddRatUiState())
    val uiState: StateFlow<AddRatUiState> = _uiState.asStateFlow()

    private val _events = MutableStateFlow<AddRatEvent?>(null)
    val events: StateFlow<AddRatEvent?> = _events.asStateFlow()

    fun onEventConsumed() {
        _events.value = null
    }

    fun onNameChanged(name: String) {
        _uiState.update { it.copy(name = name, nameError = validateName(name)) }
    }

    fun onWeightChanged(weight: String) {
        _uiState.update { it.copy(weight = weight, weightError = validateWeight(weight)) }
    }

    fun onColorChanged(color: String) {
        _uiState.update { it.copy(color = color) }
    }

    fun onDescriptionChanged(description: String) {
        _uiState.update { it.copy(description = description) }
    }

    fun onPhotoUriChanged(photoUri: String?) {
        _uiState.update { it.copy(photoUri = photoUri) }
    }

    fun saveRat(rat: Rat) {
        val nameError = validateName(rat.name)
        val weightError = validateWeight(rat.weight.toString())

        if (nameError != null || weightError != null) {
            _uiState.update { it.copy(nameError = nameError, weightError = weightError) }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }

            val result = addRatUseCase(rat)
            _uiState.update { it.copy(isSaving = false) }

            _events.value = when {
                result.isSuccess -> AddRatEvent.Saved
                else -> AddRatEvent.Error(result.exceptionOrNull()?.message ?: "Неизвестная ошибка")
            }
        }
    }

    private fun validateName(name: String): String? {
        return when {
            name.isBlank() -> "Имя обязательно"
            name.length < 2 -> "Минимум 2 символа"
            else -> null
        }
    }

    private fun validateWeight(weight: String): String? {
        return when {
            weight.isBlank() -> "Вес обязателен"
            weight.toFloatOrNull() == null -> "Некорректное число"
            weight.toFloat() <= 0 -> "Вес должен быть больше 0"
            else -> null
        }
    }
}

sealed class AddRatEvent {
    object  Saved : AddRatEvent()
    data class Error(val message: String) : AddRatEvent()
}

data class AddRatUiState(
    val name: String = "",
    val weight: String = "",
    val color: String = "",
    val description: String = "",
    val birthDate: Long = System.currentTimeMillis(),
    val photoUri: String? = null,
    val nameError: String? = null,
    val weightError: String? = null,
    val isSaving: Boolean = false
)