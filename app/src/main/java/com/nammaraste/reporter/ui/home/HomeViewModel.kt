package com.nammaraste.reporter.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaraste.reporter.data.local.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val userName: String = "",
    val recentReport: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadUserName()
    }

    private fun loadUserName() {
        viewModelScope.launch {
            val name = preferencesManager.userName.first()
            _uiState.value = _uiState.value.copy(userName = name ?: "")
        }
    }

    fun setRecentReport(ticketId: String) {
        _uiState.value = _uiState.value.copy(recentReport = ticketId)
    }

    fun clearRecentReport() {
        _uiState.value = _uiState.value.copy(recentReport = null)
    }
}