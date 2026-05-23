package com.ratanapps.consultoapp.ui.features.booking.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ratanapps.consultoapp.domain.model.Booking
import com.ratanapps.consultoapp.domain.usecase.BookingListUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookingListViewModel @Inject constructor(val bookingListUsecase: BookingListUsecase) : ViewModel() {

    private val _bookingListUIState = MutableStateFlow(BookingListUIState())
    val bookingListUIState: StateFlow<BookingListUIState> = _bookingListUIState

    var recompositionCount = 0

    init {
        getDoctorList()
    }

    fun getDoctorList() {
        viewModelScope.launch {
            _bookingListUIState.value = _bookingListUIState.value.copy(
                isLoading = true
            )

            try {
                val doctorList = bookingListUsecase.getBookingList()

                _bookingListUIState.value = _bookingListUIState.value.copy(
                    bookingList = doctorList,
                    isLoading = false,
                    isSuccess = true,
                    isFailure = false
                )

            } catch (exception: Exception) {
                _bookingListUIState.value = _bookingListUIState.value.copy(
                    isLoading = false,
                    isSuccess = false,
                    isFailure = true,
                    error = exception.message ?: "Something went wrong"
                )
            }
        }
    }
}

data class BookingListUIState (
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val isFailure: Boolean = false,
    val error: String? = null,
    val bookingList: List<Booking> = emptyList()
)
