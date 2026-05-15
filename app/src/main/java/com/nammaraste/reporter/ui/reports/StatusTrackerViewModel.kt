package com.nammaraste.reporter.ui.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaraste.reporter.domain.model.Report
import com.nammaraste.reporter.domain.usecase.GetReportByTicketIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StatusTrackerUiState(
    val ticketId: String = "",
    val report: Report? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class StatusTrackerViewModel @Inject constructor(
    private val getReportByTicketIdUseCase: GetReportByTicketIdUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatusTrackerUiState())
    val uiState: StateFlow<StatusTrackerUiState> = _uiState.asStateFlow()

    fun onTicketIdChange(ticketId: String) {
        _uiState.value = _uiState.value.copy(ticketId = ticketId, error = null)
    }

    fun searchReport() {
        val ticketId = _uiState.value.ticketId.trim()
        if (ticketId.isBlank()) {
            _uiState.value = _uiState.value.copy(error = "Please enter a Ticket ID")
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val report = getReportByTicketIdUseCase(ticketId)
                _uiState.value = _uiState.value.copy(
                    report = report,
                    isLoading = false,
                    error = if (report == null) "No report found with this Ticket ID" else null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to search: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}