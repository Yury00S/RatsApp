package com.apxnord.ratsapp.presentation.main

import java.util.Calendar
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apxnord.ratsapp.data.repository.RatRepository
import com.apxnord.ratsapp.domain.model.Rat
import com.apxnord.ratsapp.domain.usecase.DeleteRatUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: RatRepository,
    private val deleteRatUseCase: DeleteRatUseCase
) : ViewModel() {
    val uiState: StateFlow<MainUiState> = repository.allRats
        .map { rats ->
        val total = rats.size
        val sumWeight = if (total > 0) rats.map { it.weight }.sum() else 0f
        val nextBirthday = calculateNextBirthday(rats)

        MainUiState(
            totalRats = total,
            sumWeight = sumWeight,
            nextBirthday = nextBirthday,
            rats = rats,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainUiState()
    )

    private fun calculateNextBirthday(rats: List<Rat>): NextBirthdayInfo? {
        if (rats.isEmpty()) return null

        val now = Calendar.getInstance()
        var closestInfo: NextBirthdayInfo? = null
        var minDays = Int.MAX_VALUE

        rats.forEach { rat ->
            val birthCal = Calendar.getInstance().apply { timeInMillis = rat.birthDate }
            val nextBirthdayCal = Calendar.getInstance().apply {
                set(Calendar.DAY_OF_MONTH, birthCal.get(Calendar.DAY_OF_MONTH))
                set(Calendar.MONTH, birthCal.get(Calendar.MONTH))

                if (before(now)) add(Calendar.YEAR, 1)
            }

            val daysDiff = ((nextBirthdayCal.timeInMillis - now.timeInMillis) / (1000 * 60 * 60 * 24)).toInt()

            if (daysDiff < minDays) {
                minDays = daysDiff
                val age = nextBirthdayCal.get(Calendar.YEAR) - birthCal.get(Calendar.YEAR)
                closestInfo = NextBirthdayInfo(rat.name, daysDiff, age)
            }
        }
        return closestInfo
    }

    fun deleteRat(ratId: Int) {
        viewModelScope.launch {
            val result = deleteRatUseCase(ratId)
            if (result.isFailure) {
                android.util.Log.e("MainViewModel", "Delete failed: ${result.exceptionOrNull()?.message}")
            }
        }
    }
}