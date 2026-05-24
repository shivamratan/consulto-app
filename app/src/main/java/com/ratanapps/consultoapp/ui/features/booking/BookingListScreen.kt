package com.ratanapps.consultoapp.ui.features.booking

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ratanapps.consultoapp.R
import com.ratanapps.consultoapp.domain.model.Booking
import com.ratanapps.consultoapp.domain.model.Doctor
import com.ratanapps.consultoapp.ui.features.booking.component.BookingListContent
import com.ratanapps.consultoapp.ui.features.booking.component.BookingListTopbar
import com.ratanapps.consultoapp.ui.features.booking.viewmodel.BookingListUIState
import com.ratanapps.consultoapp.ui.features.booking.viewmodel.BookingListViewModel
import com.ratanapps.consultoapp.ui.features.doctorlist.component.DoctorListContent
import com.ratanapps.consultoapp.ui.features.doctorlist.component.EmptyDoctorListContent
import com.ratanapps.consultoapp.ui.features.doctorlist.component.LoadingOverlay
import com.ratanapps.consultoapp.ui.features.doctorlist.viewmodel.DoctorListUIState
import com.ratanapps.consultoapp.ui.features.doctorlist.viewmodel.DoctorListViewModel
import com.ratanapps.consultoapp.utils.AppUtils

@Composable
fun BookingListScreen(
    modifier: Modifier = Modifier,
    viewModel: BookingListViewModel,
    onBookingClick: (Booking) -> Unit,
    onBackClick: () -> Unit = {}
) {

    val bookingListUIState by viewModel.bookingListUIState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    BookingListSideEffect(bookingListUIState, context)

    if (bookingListUIState.isLoading) {
        LoadingOverlay()
    } else {
        Scaffold(
            topBar = { BookingListTopbar { onBackClick.invoke() } }
        ) { innerPadding ->
            Box(modifier = modifier.padding(innerPadding)) {
                if (bookingListUIState.bookingList.isEmpty()) {
                    EmptyDoctorListContent(modifier = modifier)
                } else {
                    BookingListContent(
                        modifier = modifier,
                        bookingList = bookingListUIState.bookingList,
                        onBookingClick = onBookingClick
                    )
                }
            }
        }
    }

    SideEffect {
        viewModel.recompositionCount += 1
        Log.d("DoctorListScreen", "DoctorList Screen Recomposition ${viewModel.recompositionCount}")
    }
}

@Composable
fun BookingListSideEffect(bookingListUIState: BookingListUIState, context: Context) {
    LaunchedEffect(bookingListUIState.isFailure) {
        if (bookingListUIState.isFailure) {
            AppUtils.showLongToast(
                context,
                bookingListUIState.error ?: context.getString(R.string.something_went_wrong)
            )
        }
    }

    LaunchedEffect(bookingListUIState.isSuccess) {
        if (bookingListUIState.isSuccess) {
            /*AppUtils.showLongToast(
                context,
                context.getString(R.string.doctor_list_fetched_successfully)
            )*/
        }
    }

}