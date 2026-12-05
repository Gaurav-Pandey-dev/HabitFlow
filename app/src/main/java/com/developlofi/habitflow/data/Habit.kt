package com.developlofi.habitflow.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val habitId:Int = 0,
    val name:String,
    val description:String = "",
    val category: String,
    val frequency:String = "Every day",
    val selectedDays:String = "",
    val reminderTime:String = "",
    val isActive:Boolean = true
    )
