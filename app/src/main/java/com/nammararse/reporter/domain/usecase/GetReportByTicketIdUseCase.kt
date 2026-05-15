package com.nammaraste.reporter.domain.usecase

import com.nammaraste.reporter.domain.model.Report
import com.nammaraste.reporter.domain.repository.ReportRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetReportByTicketIdUseCase @Inject constructor(
    private val repository: ReportRepository
) {
    suspend operator fun invoke(ticketId: String): Report? {
        return repository.getReportByTicketId(ticketId)
    }

    fun observe(ticketId: String): Flow<Report?> {
        return repository.observeReportByTicketId(ticketId)
    }
}