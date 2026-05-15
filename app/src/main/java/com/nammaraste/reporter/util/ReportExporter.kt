package com.nammaraste.reporter.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import com.nammaraste.reporter.domain.model.Report
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReportExporter @Inject constructor(
    private val context: Context
) {
    fun exportToCsv(reports: List<Report>): Uri? {
        if (reports.isEmpty()) return null

        return try {
            val exportDir = File(context.cacheDir, "exports")
            if (!exportDir.exists()) exportDir.mkdirs()

            val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
            val fileName = "nammaraste_reports_$timestamp.csv"
            val file = File(exportDir, fileName)

            FileWriter(file).use { writer ->
                writer.appendLine("Ticket ID,Issue Type,Status,Latitude,Longitude,User,Date")

                val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                reports.forEach { report ->
                    val line = listOf(
                        report.ticketId,
                        report.issueType.displayName,
                        report.status.displayName,
                        report.latitude.toString(),
                        report.longitude.toString(),
                        report.userName,
                        dateFormat.format(Date(report.timestamp))
                    ).joinToString(",") { escapeCSV(it) }
                    writer.appendLine(line)
                }
            }

            getFileUri(file)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun exportToText(reports: List<Report>): Uri? {
        if (reports.isEmpty()) return null

        return try {
            val exportDir = File(context.cacheDir, "exports")
            if (!exportDir.exists()) exportDir.mkdirs()

            val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
            val fileName = "nammaraste_reports_$timestamp.txt"
            val file = File(exportDir, fileName)

            FileWriter(file).use { writer ->
                writer.appendLine("=== Namma-Raste Reports Export ===")
                writer.appendLine("Generated: ${SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())}")
                writer.appendLine("Total Reports: ${reports.size}")
                writer.appendLine()

                val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                reports.forEachIndexed { index, report ->
                    writer.appendLine("--- Report #${index + 1} ---")
                    writer.appendLine("Ticket ID: ${report.ticketId}")
                    writer.appendLine("Issue Type: ${report.issueType.displayName}")
                    writer.appendLine("Status: ${report.status.displayName}")
                    writer.appendLine("Location: ${report.latitude}, ${report.longitude}")
                    writer.appendLine("Date: ${dateFormat.format(Date(report.timestamp))}")
                    writer.appendLine("User: ${report.userName}")
                    writer.appendLine()
                }
            }

            getFileUri(file)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun shareExport(Uri: Uri) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, Uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Export Reports"))
    }

    private fun escapeCSV(value: String): String {
        return if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            "\"${value.replace("\"", "\"\"")}\""
        } else {
            value
        }
    }

    private fun getFileUri(file: File): Uri {
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
    }
}