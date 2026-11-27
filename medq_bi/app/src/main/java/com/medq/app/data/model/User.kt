package com.medq.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val role: UserRole,
    val address: String = "12, Palm Grove Road, Mumbai",
    val bloodGroup: String = "B+",
    val allergies: String = "None",
    val chronicConditions: String = "None",
    val age: Int = 27,
    val gender: String = "Male"
)
