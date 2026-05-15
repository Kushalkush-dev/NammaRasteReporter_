package com.nammaraste.reporter.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.nammaraste.reporter.data.local.dao.ReportDao
import com.nammaraste.reporter.data.local.entity.ReportEntity

@Database(
    entities = [ReportEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun reportDao(): ReportDao
}