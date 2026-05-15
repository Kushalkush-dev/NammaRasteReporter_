package com.nammaraste.reporter.di

import android.content.Context
import com.nammaraste.reporter.util.NetworkConnectivityObserver
import com.nammaraste.reporter.util.ReportExporter
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UtilsModule {

    @Provides
    @Singleton
    fun provideNetworkConnectivityObserver(
        @ApplicationContext context: Context
    ): NetworkConnectivityObserver {
        return NetworkConnectivityObserver(context)
    }

    @Provides
    @Singleton
    fun provideReportExporter(
        @ApplicationContext context: Context
    ): ReportExporter {
        return ReportExporter(context)
    }
}