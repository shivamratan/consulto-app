package com.ratanapps.consultoapp.ui.features.doctorlist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ratanapps.consultoapp.domain.model.Doctor
import com.ratanapps.consultoapp.domain.repo.AppRepository
import com.ratanapps.consultoapp.domain.usecase.DoctorListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DoctorListViewModel @Inject constructor(val doctorListUseCase: DoctorListUseCase): ViewModel() {

    private val _doctorListUIState = MutableStateFlow<DoctorListUIState>(DoctorListUIState())
    val doctorListUIState: StateFlow<DoctorListUIState> = _doctorListUIState

    var recompositionCount = 0

    init {
        getDoctorList()
    }

    fun getDoctorList() {
        viewModelScope.launch {
            _doctorListUIState.value = _doctorListUIState.value.copy(
                isLoading = true
            )

            try {
                val doctorList = doctorListUseCase.getDoctorList()

                _doctorListUIState.value = _doctorListUIState.value.copy(
                    doctorList = doctorList,
                    isLoading = false,
                    isSuccess = true,
                    isFailure = false
                )

            } catch (exception: Exception) {
                _doctorListUIState.value = _doctorListUIState.value.copy(
                    isLoading = false,
                    isSuccess = false,
                    isFailure = true,
                    error = exception.message ?: "Something went wrong"
                )
            }
        }
    }
}

data class DoctorListUIState(
    val doctorList: List<Doctor> = listOf(),
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val isFailure: Boolean = false,
    val error: String? = null
)