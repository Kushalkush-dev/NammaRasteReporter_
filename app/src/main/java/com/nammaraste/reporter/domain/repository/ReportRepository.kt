package com.nammaraste.reporter.domain.repository

import com.nammaraste.reporter.domain.model.Report
import com.nammaraste.reporter.domain.model.ReportStatus
import kotlinx.coroutines.flow.Flow

interface ReportRepository {
    suspend fun createReport(
        issueType: String,
        photoPath: String,
        latitude: Double,
        longitude: Double,
        userName: String
    ): Report

    suspend fun getReportByTicketId(ticketId: String): Report?

    fun observeReportByTicketId(ticketId: String): Flow<Report?>

    fun getReportsByUser(userName: String): Flow<List<Report>>

    suspend fun updateStatus(ticketId: String, status: ReportStatus)

    suspend fun deleteReport(ticketId: String)
}