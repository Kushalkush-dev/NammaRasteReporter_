package com.nammaraste.reporter.domain.model

data class Report(
    val ticketId: String,
    val issueType: IssueType,
    val photoPath: String,
    val latitude: Double,
    val longitude: Double,
    val status: ReportStatus,
    val userName: String,
    val timestamp: Long,
    val description: String = ""
)

enum class IssueType(val displayName: String) {
    POTHOLE("Pothole"),
    BROKEN_STREETLIGHT("Broken Streetlight")
}

enum class ReportStatus(val displayName: String) {
    SUBMITTED("Submitted"),
    IN_PROGRESS("In Progress"),
    RESOLVED("Resolved")
}