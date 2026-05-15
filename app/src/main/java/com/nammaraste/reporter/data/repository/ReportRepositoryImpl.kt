package com.nammaraste.reporter.data.repository

import com.nammaraste.reporter.data.local.dao.ReportDao
import com.nammaraste.reporter.data.local.entity.ReportEntity
import com.nammaraste.reporter.domain.model.IssueType
import com.nammaraste.reporter.domain.model.Report
import com.nammaraste.reporter.domain.model.ReportStatus
import com.nammaraste.reporter.domain.repository.ReportRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID
import javax.inject.Inject

class ReportRepositoryImpl @Inject constructor(
    private val reportDao: ReportDao
) : ReportRepository {

    override suspend fun createReport(
        issueType: String,
        photoPath: String,
        latitude: Double,
        longitude: Double,
        userName: String
    ): Report {
        val ticketId = generateTicketId()
        val timestamp = System.currentTimeMillis()

        val entity = ReportEntity(
            ticketId = ticketId,
            issueType = issueType,
            photoPath = photoPath,
            latitude = latitude,
            longitude = longitude,
            status = ReportStatus.SUBMITTED.name,
            userName = userName,
            timestamp = timestamp
        )

        reportDao.insertReport(entity)

        return entity.toDomain()
    }

    override suspend fun getReportByTicketId(ticketId: String): Report? {
        return reportDao.getReportByTicketId(ticketId)?.toDomain()
    }

    override fun observeReportByTicketId(ticketId: String): Flow<Report?> {
        return reportDao.observeReportByTicketId(ticketId).map { it?.toDomain() }
    }

    override fun getReportsByUser(userName: String): Flow<List<Report>> {
        return reportDao.getReportsByUser(userName).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun updateStatus(ticketId: String, status: ReportStatus) {
        reportDao.updateStatus(ticketId, status.name)
    }

    override suspend fun deleteReport(ticketId: String) {
        reportDao.deleteReport(ticketId)
    }

    private fun generateTicketId(): String {
        val dateFormat = SimpleDateFormat("yyyyMMdd", Locale.getDefault())
        val datePart = dateFormat.format(Date())
        val randomPart = UUID.randomUUID().toString().take(6).uppercase()
        return "NR-$datePart-$randomPart"
    }

    private fun ReportEntity.toDomain(): Report {
        return Report(
            ticketId = ticketId,
            issueType = IssueType.valueOf(issueType),
            photoPath = photoPath,
            latitude = latitude,
            longitude = longitude,
            status = ReportStatus.valueOf(status),
            userName = userName,
            timestamp = timestamp,
            description = description
        )
    }
}