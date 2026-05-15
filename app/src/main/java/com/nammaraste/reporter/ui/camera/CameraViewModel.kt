package com.nammaraste.reporter.ui.camera

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.nammaraste.reporter.data.local.PreferencesManager
import com.nammaraste.reporter.domain.model.IssueType
import com.nammaraste.reporter.domain.model.Report
import com.nammaraste.reporter.domain.usecase.CreateReportUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.io.File
import javax.inject.Inject

data class CameraUiState(
    val hasCameraPermission: Boolean = false,
    val hasLocationPermission: Boolean = false,
    val capturedPhotoUri: Uri? = null,
    val currentLocation: Location? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val createdReport: Report? = null,
    val showTypeSelector: Boolean = false
)

@HiltViewModel
class CameraViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val createReportUseCase: CreateReportUseCase,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(CameraUiState())
    val uiState: StateFlow<CameraUiState> = _uiState.asStateFlow()

    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    init {
        checkPermissions()
    }

    fun checkPermissions() {
        val cameraGranted = ContextCompat.checkSelfPermission(
            context, Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

        val locationGranted = ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        _uiState.value = _uiState.value.copy(
            hasCameraPermission = cameraGranted,
            hasLocationPermission = locationGranted
        )

        if (locationGranted) {
            fetchLocation()
        }
    }

    fun onPermissionsResult(cameraGranted: Boolean, locationGranted: Boolean) {
        _uiState.value = _uiState.value.copy(
            hasCameraPermission = cameraGranted,
            hasLocationPermission = locationGranted
        )
        if (locationGranted) {
            fetchLocation()
        }
    }

    private fun fetchLocation() {
        viewModelScope.launch {
            try {
                val cancellationToken = CancellationTokenSource()
                val location = fusedLocationClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    cancellationToken.token
                ).await()
                _uiState.value = _uiState.value.copy(currentLocation = location)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = "Failed to get location: ${e.message}")
            }
        }
    }

    fun onPhotoCaptured(uri: Uri) {
        _uiState.value = _uiState.value.copy(capturedPhotoUri = uri, showTypeSelector = true)
    }

    fun onTypeSelected(issueType: IssueType) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val photoPath = _uiState.value.capturedPhotoUri?.toString() ?: ""
            val location = _uiState.value.currentLocation

            if (location == null) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Location not available. Please enable GPS."
                )
                return@launch
            }

            val userName = preferencesManager.userName.first() ?: "Unknown"

            try {
                val report = createReportUseCase(
                    issueType = issueType,
                    photoPath = photoPath,
                    latitude = location.latitude,
                    longitude = location.longitude,
                    userName = userName
                )
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    createdReport = report,
                    showTypeSelector = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to create report: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun createPhotoFile(): File {
        val photosDir = File(context.filesDir, "photos")
        if (!photosDir.exists()) {
            photosDir.mkdirs()
        }
        return File(photosDir, "photo_${System.currentTimeMillis()}.jpg")
    }
}