package com.developlofi.habitflow.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Insert
    suspend fun insertHabit(habit: Habit): Long

    @Insert
    suspend fun insertHabits(habits:List<Habit>)

    @Query("SELECT * FROM habits WHERE isActive = 1 ORDER BY habitId DESC")
    fun getActiveHabits(): Flow<List<Habit>>


    @Query("SELECT * FROM habits ORDER BY habitId DESC")
    fun getAllHabits(): Flow<List<Habit>>


    @Delete
    suspend fun deleteHabit(habit: Habit)

    @Query("UPDATE habits SET isActive = 0 WHERE habitId = :id")
    suspend fun deactivateHabit(id:Int)

}