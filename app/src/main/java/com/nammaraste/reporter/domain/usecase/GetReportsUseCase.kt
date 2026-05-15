package com.nammaraste.reporter.domain.usecase

import com.nammaraste.reporter.domain.model.Report
import com.nammaraste.reporter.domain.repository.ReportRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetReportsUseCase @Inject constructor(
    private val repository: ReportRepository
) {
    operator fun invoke(userName: String): Flow<List<Report>> {
        return repository.getReportsByUser(userName)
    }
}