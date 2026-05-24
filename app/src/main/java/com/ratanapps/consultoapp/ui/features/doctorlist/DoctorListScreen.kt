package com.ratanapps.consultoapp.ui.features.doctorlist

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ratanapps.consultoapp.R
import com.ratanapps.consultoapp.domain.model.Doctor
import com.ratanapps.consultoapp.ui.features.doctorlist.component.DoctorListContent
import com.ratanapps.consultoapp.ui.features.doctorlist.component.DoctorListTopbar
import com.ratanapps.consultoapp.ui.features.doctorlist.component.EmptyDoctorListContent
import com.ratanapps.consultoapp.ui.features.doctorlist.component.LoadingOverlay
import com.ratanapps.consultoapp.ui.features.doctorlist.viewmodel.DoctorListUIState
import com.ratanapps.consultoapp.ui.features.doctorlist.viewmodel.DoctorListViewModel
import com.ratanapps.consultoapp.utils.AppUtils

@Composable
fun DoctorListScreen(
    modifier: Modifier = Modifier,
    viewModel: DoctorListViewModel,
    onDoctorClick: (Doctor) -> Unit,
    onBackClick: () -> Unit = {}
) {

    val doctorListUIState by viewModel.doctorListUIState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    DoctorListSideEffect(doctorListUIState, context)

    if (doctorListUIState.isLoading) {
        LoadingOverlay()
    } else {

        Scaffold(
            topBar = { DoctorListTopbar(onBackClick) }
        ) { innerPadding ->
            Box(modifier = modifier.padding(innerPadding)) {
            if (doctorListUIState.doctorList.isEmpty()) {
                EmptyDoctorListContent(modifier = modifier)
            } else {
                DoctorListContent(
                    modifier = modifier,
                    doctorList = doctorListUIState.doctorList,
                    onDoctorClick = onDoctorClick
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
fun DoctorListSideEffect(doctorListUIState: DoctorListUIState, context: Context) {
    LaunchedEffect(doctorListUIState.isFailure) {
        if (doctorListUIState.isFailure) {
            AppUtils.showLongToast(
                context,
                doctorListUIState.error ?: context.getString(R.string.something_went_wrong)
            )
        }
    }

    LaunchedEffect(doctorListUIState.isSuccess) {
        if (doctorListUIState.isSuccess) {
            /*AppUtils.showLongToast(
                context,
                context.getString(R.string.doctor_list_fetched_successfully)
            )*/
        }
    }

}



