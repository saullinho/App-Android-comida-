package com.example.data.repository

import com.example.data.database.MealCheck
import com.example.data.database.NutritionDao
import com.example.data.database.UserProfile
import com.example.data.database.WeightLog
import kotlinx.coroutines.flow.Flow

class NutritionRepository(private val nutritionDao: NutritionDao) {

    val userProfile: Flow<UserProfile?> = nutritionDao.getUserProfileFlow()

    val weightLogs: Flow<List<WeightLog>> = nutritionDao.getAllWeightLogsFlow()

    suspend fun getActiveProfile(): UserProfile? = nutritionDao.getUserProfile()

    suspend fun saveProfile(profile: UserProfile) {
        nutritionDao.saveUserProfile(profile)
    }

    suspend fun getLogsDirectly(): List<WeightLog> = nutritionDao.getAllWeightLogs()

    suspend fun logWeight(log: WeightLog) {
        nutritionDao.insertWeightLog(log)
    }

    suspend fun deleteLog(id: Int) {
        nutritionDao.deleteWeightLogById(id)
    }

    fun getMealChecksFlow(date: String): Flow<List<MealCheck>> {
        return nutritionDao.getMealChecksForDateFlow(date)
    }

    suspend fun getMealChecks(date: String): List<MealCheck> {
        return nutritionDao.getMealChecksForDate(date)
    }

    suspend fun toggleMealCheck(mealId: String, isChecked: Boolean, date: String) {
        nutritionDao.saveMealCheck(MealCheck(mealId, isChecked, date))
    }

    suspend fun maintenanceDailyChecks(date: String) {
        nutritionDao.clearOldMealChecks(date)
    }
}
