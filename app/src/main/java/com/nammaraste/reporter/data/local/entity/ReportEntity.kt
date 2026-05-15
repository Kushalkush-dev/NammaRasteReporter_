package com.nammaraste.reporter.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey
    val ticketId: String,
    val issueType: String,
    val photoPath: String,
    val latitude: Double,
    val longitude: Double,
    val status: String,
    val userName: String,
    val timestamp: Long,
    val description: String = ""
)