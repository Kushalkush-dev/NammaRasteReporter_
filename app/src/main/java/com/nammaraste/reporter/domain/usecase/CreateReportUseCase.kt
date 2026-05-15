package com.nammaraste.reporter.domain.usecase

import com.nammaraste.reporter.domain.model.IssueType
import com.nammaraste.reporter.domain.model.Report
import com.nammaraste.reporter.domain.repository.ReportRepository
import javax.inject.Inject

class CreateReportUseCase @Inject constructor(
    private val repository: ReportRepository
) {
    suspend operator fun invoke(
        issueType: IssueType,
        photoPath: String,
        latitude: Double,
        longitude: Double,
        userName: String
    ): Report {
        return repository.createReport(
            issueType = issueType.name,
            photoPath = photoPath,
            latitude = latitude,
            longitude = longitude,
            userName = userName
        )
    }
}