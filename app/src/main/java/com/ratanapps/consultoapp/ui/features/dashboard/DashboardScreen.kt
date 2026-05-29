package com.ratanapps.consultoapp.ui.features.dashboard

import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardBannerSlider
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardCategoryList
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardDoctorTile
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardSearchBar
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardTopBar

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    onSeeAllClicked: ()-> Unit,
    onNotificationClicked: ()->Unit
) {

    val categoryList = listOf<String>(
        "Dentist", "Therapist", "Surgeons", "Dermatologist", "Gyancologist", "Oncologist", "Pathologist","Pshychologist"
    )

    Scaffold(modifier = modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 7.dp),topBar = {
        DashboardTopBar(
            modifier,
            onNotificationClick = {
                onNotificationClicked.invoke()
            }
        )
    }) { innerPadding ->

        Column(modifier = Modifier.fillMaxSize().padding(innerPadding).verticalScroll(
            rememberScrollState()
        )) {
            Spacer(modifier = Modifier.height(15.dp))
            DashboardSearchBar()
            Spacer(modifier = Modifier.height(15.dp))
            DashboardBannerSlider()
            Spacer(modifier = Modifier.height(15.dp))
            DashboardCategoryList(modifier = modifier, categoryList)
            Spacer(modifier = Modifier.height(35.dp))
            DashboardDoctorTile(modifier = modifier, onSeeAllClicked = onSeeAllClicked)
        }
    }
}