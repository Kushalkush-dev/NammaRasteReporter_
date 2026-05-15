package com.nammaraste.reporter.ui.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaraste.reporter.data.local.PreferencesManager
import com.nammaraste.reporter.domain.model.Report
import com.nammaraste.reporter.domain.usecase.GetReportsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MyReportsUiState(
    val reports: List<Report> = emptyList(),
    val isLoading: Boolean = true,
    val userName: String = ""
)

@HiltViewModel
class MyReportsViewModel @Inject constructor(
    private val getReportsUseCase: GetReportsUseCase,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(MyReportsUiState())
    val uiState: StateFlow<MyReportsUiState> = _uiState.asStateFlow()

    init {
        loadReports()
    }

    private fun loadReports() {
        viewModelScope.launch {
            val userName = preferencesManager.userName.first() ?: ""
            _uiState.value = _uiState.value.copy(userName = userName)

            getReportsUseCase(userName).collect { reports ->
                _uiState.value = _uiState.value.copy(
                    reports = reports,
                    isLoading = false
                )
            }
        }
    }

    fun refresh() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        loadReports()
    }
}