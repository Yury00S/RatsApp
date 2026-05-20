// файл: presentation/treatment/TreatmentViewModel.kt

package com.apxnord.ratsapp.presentation.treatment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apxnord.ratsapp.domain.model.Medication
import com.apxnord.ratsapp.domain.model.TreatmentPrescription
import com.apxnord.ratsapp.domain.usecase.CalculateDosageForFormUseCase
import com.apxnord.ratsapp.domain.usecase.CalculateDoseUseCase
import com.apxnord.ratsapp.domain.usecase.CreateTreatmentPrescriptionUseCase
import com.apxnord.ratsapp.domain.usecase.DeleteTreatmentPrescriptionUseCase
import com.apxnord.ratsapp.domain.usecase.DoseCalculationResult
import com.apxnord.ratsapp.domain.usecase.GetActivePrescriptionsUseCase
import com.apxnord.ratsapp.domain.usecase.GetMedicationsUseCase
import com.apxnord.ratsapp.domain.usecase.UpdateTreatmentPrescriptionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

// файл: presentation/treatment/TreatmentViewModel.kt

@HiltViewModel
class TreatmentViewModel @Inject constructor(
    private val getMedications: GetMedicationsUseCase,
    private val calculateDosageForForm: CalculateDosageForFormUseCase,
    private val getActivePrescriptions: GetActivePrescriptionsUseCase,
    private val createPrescription: CreateTreatmentPrescriptionUseCase,
    private val updatePrescription: UpdateTreatmentPrescriptionUseCase,
    private val deletePrescription: DeleteTreatmentPrescriptionUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TreatmentUiState())
    val uiState: StateFlow<TreatmentUiState> = _uiState.asStateFlow()

    // Загрузка данных
    fun loadMedications() { /* как было */ }
    fun loadPrescriptions(ratId: Int) {
        viewModelScope.launch {
            getActivePrescriptions(ratId).collect { prescriptions ->
                _uiState.update { it.copy(activePrescriptions = prescriptions) }
            }
        }
    }

    // Поиск и фильтрация
    fun searchMedications(query: String, categoryFilter: String?) { /* фильтруем по названию и категории */ }

    // Расчёт дозы с учётом формы
    fun calculateDosage(petWeight: Float, medication: Medication) {
        val result = calculateDosageForForm(petWeight, medication)
        _uiState.update { it.copy(currentDosageResult = result) }
    }

    // Создание назначения
    fun createPrescription(ratId: Int, medication: Medication, startDate: Long, endDate: Long, dosageNote: String?) {
        viewModelScope.launch {
            val dosageResult = calculateDosageForForm(_uiState.value.petWeight, medication)
            val prescription = TreatmentPrescription(
                id = 0, ratId = ratId, medicationId = medication.id,
                medicationName = medication.name,
                startDate = startDate, endDate = endDate,
                dosage = dosageResult.displayText, dosageNote = dosageNote,
                isActive = true, completed = false
            )
            val result = createPrescription(prescription)
            // Обработка результата...
        }
    }

    // Редактирование/удаление
    fun updatePrescription(prescription: TreatmentPrescription) { /* ... */ }
    fun deletePrescription(id: Int) { /* ... */ }
    fun stopPrescription(id: Int) { /* isActive = false */ }
    fun clearDosageResult() {
        TODO("Not yet implemented")
    }
}

data class TreatmentUiState(
    val ratId: Int = 0,
    val petWeight: Float = 0f,
    val allMedications: List<Medication> = emptyList(),
    val medications: List<Medication> = emptyList(),  // отфильтрованные
    val activePrescriptions: List<TreatmentPrescription> = emptyList(),
    val searchQuery: String = "",
    val categoryFilter: String? = null,
    val currentDosageResult: CalculateDosageForFormUseCase.DosageResult? = null,
    val selectedMedication: Medication? = null,  // для формы создания
    val isLoading: Boolean = true,
    val error: String? = null
)