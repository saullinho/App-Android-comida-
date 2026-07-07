package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.database.MealCheck
import com.example.data.database.UserProfile
import com.example.data.database.WeightLog
import com.example.data.repository.NutritionRepository
import com.example.data.FoodOption
import androidx.compose.runtime.mutableStateMapOf
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

sealed interface AdjustmentResult {
    data class Success(val change: Int, val message: String) : AdjustmentResult
    data object KeepCurrent : AdjustmentResult
}

class NutritionViewModel(private val repository: NutritionRepository) : ViewModel() {

    val substitutedFoods = mutableStateMapOf<String, FoodOption>()

    val userProfile: StateFlow<UserProfile?> = repository.userProfile
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val weightLogs: StateFlow<List<WeightLog>> = repository.weightLogs
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _todayDate = MutableStateFlow(getTodayDateString())
    val todayDate = _todayDate.asStateFlow()

    private val _mealChecks = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val mealChecks = _mealChecks.asStateFlow()

    init {
        viewModelScope.launch {
            repository.maintenanceDailyChecks(getTodayDateString())
            observeMealChecks()
        }
    }

    private fun getTodayDateString(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    }

    private var mealChecksJob: kotlinx.coroutines.Job? = null

    private fun observeMealChecks() {
        viewModelScope.launch {
            _todayDate.collect { date ->
                repository.maintenanceDailyChecks(date)
                
                mealChecksJob?.cancel()
                mealChecksJob = viewModelScope.launch {
                    repository.getMealChecksFlow(date).collect { checks ->
                        val checkMap = checks.associate { 
                            val cleanKey = it.mealId.removePrefix("${date}_")
                            cleanKey to it.isChecked 
                        }
                        _mealChecks.value = checkMap
                    }
                }
            }
        }
    }

    fun toggleMealCheck(mealKey: String, isChecked: Boolean) {
        viewModelScope.launch {
            val date = _todayDate.value
            val fullKey = "${date}_$mealKey"
            repository.toggleMealCheck(fullKey, isChecked, date)
        }
    }

    fun refreshDate() {
        _todayDate.value = getTodayDateString()
    }

    // Standard initial macro calculation using Mifflin-St Jeor
    fun calculateAndSaveProfile(
        weight: Double,
        height: Double,
        age: Int,
        gender: String,
        activityLevel: Double,
        goal: String
    ) {
        viewModelScope.launch {
            // Basal Metabolic Rate (BMR)
            val bmr = if (gender.lowercase() == "male") {
                (10 * weight) + (6.25 * height) - (5 * age) + 5
            } else {
                (10 * weight) + (6.25 * height) - (5 * age) - 161
            }

            // Total Daily Energy Expenditure (TDEE)
            val tdee = bmr * activityLevel

            // Goal adjustment
            val targetCalories = when (goal) {
                "lose" -> (tdee - 500).coerceAtLeast(1200.0).toInt()
                "gain" -> (tdee + 300).toInt()
                else -> tdee.toInt() // maintain
            }

            // Macronutrient division:
            // Protein: 2.0 g/kg (4 kcal/g)
            val targetProtein = (2.0 * weight).toInt().coerceIn(50, 250)
            val proteinKcal = targetProtein * 4

            // Fat: 0.8 g/kg (9 kcal/g)
            val targetFat = (0.8 * weight).toInt().coerceIn(35, 120)
            val fatKcal = targetFat * 9

            // Carbs: Remaining calories (4 kcal/g)
            val remainingKcal = targetCalories - proteinKcal - fatKcal
            val targetCarbs = (remainingKcal / 4).coerceAtLeast(60)

            val newProfile = UserProfile(
                weight = weight,
                height = height,
                age = age,
                gender = gender,
                activityLevel = activityLevel,
                goal = goal,
                targetCalories = targetCalories,
                targetProtein = targetProtein,
                targetCarbs = targetCarbs,
                targetFat = targetFat,
                lastAdjustmentWeek = 0
            )

            repository.saveProfile(newProfile)
        }
    }

    // Add a new weight log
    fun addWeightLog(weight: Double, complianceRate: Float, notes: String) {
        viewModelScope.launch {
            val currentLogs = repository.getLogsDirectly()
            val nextWeekNum = if (currentLogs.isEmpty()) 1 else (currentLogs.maxOf { it.weekNumber } + 1)
            val newLog = WeightLog(
                weekNumber = nextWeekNum,
                weight = weight,
                complianceRate = complianceRate,
                notes = notes
            )
            repository.logWeight(newLog)
        }
    }

    fun deleteWeightLog(id: Int) {
        viewModelScope.launch {
            repository.deleteLog(id)
        }
    }

    // Evaluates progress and suggests macro adjustments
    fun getSuggestedAdjustment(profile: UserProfile, logs: List<WeightLog>): AdjustmentResult {
        if (logs.size < 2) return AdjustmentResult.KeepCurrent

        val sortedLogs = logs.sortedBy { it.weekNumber }
        val latestLog = sortedLogs.last()
        val prevLog = sortedLogs[sortedLogs.size - 2]

        // Don't suggest adjustment if we already adjusted macros for this week log
        if (profile.lastAdjustmentWeek >= latestLog.weekNumber) {
            return AdjustmentResult.KeepCurrent
        }

        val weightDiff = latestLog.weight - prevLog.weight // positive = weight gain, negative = weight loss

        return when (profile.goal) {
            "lose" -> {
                // Optimal rate of loss is between -0.3kg and -1.0kg per week
                if (weightDiff >= -0.2) {
                    // Weight plateau or weight gained
                    val change = -150
                    AdjustmentResult.Success(
                        change = change,
                        message = "Platô de peso detectado (mudança de ${String.format(Locale.US, "%.1f", weightDiff)} kg). Sugerimos uma redução de 150 kcal para destravar a queima de gordura."
                    )
                } else if (weightDiff <= -1.3) {
                    // Too rapid weight loss (catabolism threat)
                    val change = 100
                    AdjustmentResult.Success(
                        change = change,
                        message = "Perda de peso muito rápida detectada (${String.format(Locale.US, "%.1f", weightDiff)} kg). Recomendamos aumentar +100 kcal para preservar massa magra."
                    )
                } else {
                    AdjustmentResult.KeepCurrent
                }
            }
            "gain" -> {
                // Optimal rate of muscle gain is between +0.1kg and +0.4kg per week
                if (weightDiff < 0.1) {
                    // Gained too little or lost weight
                    val change = 150
                    AdjustmentResult.Success(
                        change = change,
                        message = "Ganho de massa lento detectado (${String.format(Locale.US, "%.1f", weightDiff)} kg). Sugerimos aumentar +150 kcal para fornecer mais energia para hipertrofia."
                    )
                } else if (weightDiff >= 0.7) {
                    // Gained too much weight (likely excess fat gain)
                    val change = -100
                    AdjustmentResult.Success(
                        change = change,
                        message = "Ganho de peso muito rápido detectada (${String.format(Locale.US, "%.1f", weightDiff)} kg). Reduziremos -100 kcal para evitar acúmulo excessivo de gordura."
                    )
                } else {
                    AdjustmentResult.KeepCurrent
                }
            }
            "maintain" -> {
                if (weightDiff >= 0.6) {
                    val change = -100
                    AdjustmentResult.Success(
                        change = change,
                        message = "Seu peso subiu ${String.format(Locale.US, "%.1f", weightDiff)} kg. Ajuste sugerido: -100 kcal para reestabelecer o equilíbrio."
                    )
                } else if (weightDiff <= -0.6) {
                    val change = 100
                    AdjustmentResult.Success(
                        change = change,
                        message = "Seu peso caiu ${String.format(Locale.US, "%.1f", weightDiff)} kg. Ajuste sugerido: +100 kcal para reestabelecer a manutenção."
                    )
                } else {
                    AdjustmentResult.KeepCurrent
                }
            }
            else -> AdjustmentResult.KeepCurrent
        }
    }

    // Applies suggested calories change, re-balancing macronutrients
    fun applyAdjustment(profile: UserProfile, changeCalories: Int, activeWeek: Int) {
        viewModelScope.launch {
            val newCalories = (profile.targetCalories + changeCalories).coerceAtLeast(1200)

            // Keeping protein stable relative to current bodyweight (about 2g per kg)
            val currentWeight = profile.weight
            val targetProtein = profile.targetProtein // keep protein stable

            // Distribute changes: Fat stays stable, Carbs absorb the calorie difference
            val proteinKcal = targetProtein * 4
            val currentFatKcal = profile.targetFat * 9

            val remainingKcal = newCalories - proteinKcal - currentFatKcal
            val targetCarbs = (remainingKcal / 4).coerceAtLeast(60)

            // recalculate actual final fat in case calories are extremely low and carbs hit floor
            val finalFat = if (newCalories - (targetProtein * 4) - (targetCarbs * 4) > 0) {
                ((newCalories - (targetProtein * 4) - (targetCarbs * 4)) / 9).coerceIn(30, 150)
            } else {
                profile.targetFat
            }

            val updatedProfile = profile.copy(
                targetCalories = newCalories,
                targetCarbs = targetCarbs,
                targetFat = finalFat,
                lastAdjustmentWeek = activeWeek
            )

            repository.saveProfile(updatedProfile)
        }
    }
}

class NutritionViewModelFactory(private val repository: NutritionRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NutritionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NutritionViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
