package com.example.data.database

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1,
    val weight: Double,
    val height: Double,
    val age: Int,
    val gender: String, // "male" / "female"
    val activityLevel: Double, // 1.2 (Sedes), 1.375 (Leve), 1.55 (Moderado), 1.725 (Ativo), 1.9 (Intenso)
    val goal: String, // "lose" (emagrecer), "gain" (hipertrofia), "maintain" (manter)
    val targetCalories: Int,
    val targetProtein: Int,
    val targetCarbs: Int,
    val targetFat: Int,
    val lastAdjustmentWeek: Int = 0
)

@Entity(tableName = "weight_logs")
data class WeightLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val weekNumber: Int,
    val weight: Double,
    val timestamp: Long = System.currentTimeMillis(),
    val complianceRate: Float = 1.0f, // 0.0 to 1.0 representing meal adherence
    val notes: String = ""
)

@Entity(tableName = "meal_checks")
data class MealCheck(
    @PrimaryKey val mealId: String, // format: "yyyy-MM-dd_mealName"
    val isChecked: Boolean,
    val dateString: String
)

@Dao
interface NutritionDao {
    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    fun getUserProfileFlow(): Flow<UserProfile?>

    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    suspend fun getUserProfile(): UserProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveUserProfile(profile: UserProfile)

    @Query("SELECT * FROM weight_logs ORDER BY weekNumber ASC")
    fun getAllWeightLogsFlow(): Flow<List<WeightLog>>

    @Query("SELECT * FROM weight_logs ORDER BY weekNumber DESC")
    suspend fun getAllWeightLogs(): List<WeightLog>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeightLog(log: WeightLog)

    @Query("DELETE FROM weight_logs WHERE id = :id")
    suspend fun deleteWeightLogById(id: Int)

    @Query("SELECT * FROM meal_checks WHERE dateString = :date")
    fun getMealChecksForDateFlow(date: String): Flow<List<MealCheck>>

    @Query("SELECT * FROM meal_checks WHERE dateString = :date")
    suspend fun getMealChecksForDate(date: String): List<MealCheck>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveMealCheck(check: MealCheck)

    @Query("DELETE FROM meal_checks WHERE dateString != :date")
    suspend fun clearOldMealChecks(date: String)
}

@Database(entities = [UserProfile::class, WeightLog::class, MealCheck::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun nutritionDao(): NutritionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nutrition_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
