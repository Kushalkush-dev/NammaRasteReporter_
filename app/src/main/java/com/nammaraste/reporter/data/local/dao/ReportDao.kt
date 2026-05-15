package com.nammaraste.reporter.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.nammaraste.reporter.data.local.entity.ReportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReportDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: ReportEntity)

    @Update
    suspend fun updateReport(report: ReportEntity)

    @Query("SELECT * FROM reports WHERE ticketId = :ticketId")
    suspend fun getReportByTicketId(ticketId: String): ReportEntity?

    @Query("SELECT * FROM reports WHERE ticketId = :ticketId")
    fun observeReportByTicketId(ticketId: String): Flow<ReportEntity?>

    @Query("SELECT * FROM reports WHERE userName = :userName ORDER BY timestamp DESC")
    fun getReportsByUser(userName: String): Flow<List<ReportEntity>>

    @Query("SELECT * FROM reports ORDER BY timestamp DESC")
    fun getAllReports(): Flow<List<ReportEntity>>

    @Query("UPDATE reports SET status = :status WHERE ticketId = :ticketId")
    suspend fun updateStatus(ticketId: String, status: String)

    @Query("DELETE FROM reports WHERE ticketId = :ticketId")
    suspend fun deleteReport(ticketId: String)
}