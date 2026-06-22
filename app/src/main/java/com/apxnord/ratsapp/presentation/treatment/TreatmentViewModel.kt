// файл: presentation/treatment/TreatmentViewModel.kt

package com.apxnord.ratsapp.presentation.treatment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apxnord.ratsapp.domain.model.Medication
import com.apxnord.ratsapp.domain.model.TreatmentPrescription
import com.apxnord.ratsapp.domain.usecase.CalculateDosageForFormUseCase
import com.apxnord.ratsapp.domain.usecase.CreateTreatmentPrescriptionUseCase
import com.apxnord.ratsapp.domain.usecase.DeactivatePrescriptionUseCase
import com.apxnord.ratsapp.domain.usecase.DeleteTreatmentPrescriptionUseCase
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
    private val deletePrescription: DeleteTreatmentPrescriptionUseCase,
    private val deactivatePrescription: DeactivatePrescriptionUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TreatmentUiState())
    val uiState: StateFlow<TreatmentUiState> = _uiState.asStateFlow()

    // Загрузка данных
    fun loadMedications() {
        viewModelScope.launch {
            getMedications().collect { meds ->
                _uiState.update {
                    it.copy(
                        allMedications = meds,
                        medications = meds,
                        isLoading = false
                    )
                }
            }
        }
    }

    // Поиск и фильтрация
    fun searchMedications(query: String, categoryFilter: String?) {
        val all = _uiState.value.allMedications
        val filtered = all.filter { med ->
            (query.isBlank() || med.name.contains(
                query,
                ignoreCase = true
            ) || med.activeIngredient.contains(query, ignoreCase = true)) &&
                    (categoryFilter == null || med.category == categoryFilter)
        }
        _uiState.update {
            it.copy(
                medications = filtered,
                searchQuery = query,
                categoryFilter = categoryFilter
            )
        }
    }

    // Расчёт дозы с учётом формы
    fun calculateDosage(petWeight: Float, medication: Medication) {
        val result = calculateDosageForForm(petWeight, medication)
        _uiState.update { it.copy(currentDosageResult = result) }
    }

    // Создание назначения
    fun createPrescription(
        ratId: Int,
        medication: Medication,
        startDate: Long,
        endDate: Long,
        dosageNote: String?,
        petWeight: Float
    ) {
        viewModelScope.launch {
            val dosageResult = calculateDosageForForm(petWeight, medication)
            val prescription = TreatmentPrescription(
                id = 0, ratId = ratId, medicationId = medication.id,
                medicationName = medication.name,
                startDate = startDate, endDate = endDate,
                dosage = dosageResult.displayText, dosageNote = dosageNote,
                isActive = true, completed = false
            )
            val result = createPrescription(prescription)
            // можно обработать ошибки
        }
    }

    // Редактирование/удаление
    fun updatePrescription(prescription: TreatmentPrescription) {
        viewModelScope.launch {
            updatePrescription(prescription)
        }
    }

    fun deletePrescription(id: Int) {
        viewModelScope.launch {
            deletePrescription(id)  // это DeleteTreatmentPrescriptionUseCase
        }
    }

    // Остановить назначение
    fun stopPrescription(id: Int) {
        viewModelScope.launch {
            deactivatePrescription(id)
            // После остановки обновление списка произойдёт автоматически через Flow
        }
    }

    fun clearDosageResult() {
        _uiState.update { it.copy(currentDosageResult = null) }
    }

    // Загрузка назначений — этот метод вызывается в TreatmentScreen
    fun loadPrescriptions(ratId: Int) {
        viewModelScope.launch {
            getActivePrescriptions(ratId).collect { prescriptions ->
                _uiState.update { it.copy(activePrescriptions = prescriptions) }
            }
        }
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