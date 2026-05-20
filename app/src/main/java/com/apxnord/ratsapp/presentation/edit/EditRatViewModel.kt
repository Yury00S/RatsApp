package com.apxnord.ratsapp.presentation.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apxnord.ratsapp.domain.model.Rat
import com.apxnord.ratsapp.domain.repository.RatRepository
import com.apxnord.ratsapp.domain.usecase.DeleteRatUseCase
import com.apxnord.ratsapp.domain.usecase.EditRatUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditRatViewModel @Inject constructor(
    private val editRatUseCase: EditRatUseCase,
    private val deleteRatUseCase: DeleteRatUseCase,
    private val repository: RatRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(EditRatUiState())
    val uiState: StateFlow<EditRatUiState> = _uiState.asStateFlow()

    private val _events = MutableStateFlow<EditRatEvent?>(null)
    val events: StateFlow<EditRatEvent?> = _events.asStateFlow()

    fun onEventConsumed() {
        _events.value = null
    }

    fun loadRat(ratId: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val rat = repository.getRatById(ratId)

            if (rat != null) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        ratId = rat.id,
                        name = rat.name,
                        weight = rat.weight.toString(),
                        color = rat.color,
                        description = rat.description,
                        birthDate = rat.birthDate,
                        photoUri = rat.photoUri
                    )
                }
            } else {
                _uiState.update { it.copy(isLoading = false) }
                _events.value = EditRatEvent.Error("Питомец не найден")
            }
        }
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
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }

            val result = editRatUseCase(rat)
            _uiState.update { it.copy(isSaving = false) }

            _events.value = when {
                result.isSuccess -> EditRatEvent.Saved
                else -> EditRatEvent.Error(result.exceptionOrNull()?.message ?: "Ошибка")
            }
        }
    }


    fun deleteRat(ratId: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isDeleting = true) }
            val result = deleteRatUseCase(ratId)
            _uiState.update { it.copy(isDeleting = false) }

            _events.value = when {
                result.isSuccess -> EditRatEvent.Deleted
                else -> EditRatEvent.Error(result.exceptionOrNull()?.message ?: "Ошибка удаления")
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
            weight.toFloatOrNull() ?: 0f <= 0 -> "Вес должен быть больше 0"
            else -> null
        }
    }
}

sealed class EditRatEvent {
    object Saved : EditRatEvent()
    object Deleted : EditRatEvent()
    data class Error(val message: String) : EditRatEvent()
}

data class EditRatUiState(
    val ratId: Int = 0,
    val name: String = "",
    val weight: String = "",
    val color: String = "",
    val description: String = "",
    val birthDate: Long = System.currentTimeMillis(),
    val photoUri: String? = null,
    val nameError: String? = null,
    val weightError: String? = null,
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val isDeleting: Boolean = false
)