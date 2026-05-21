package com.ratanapps.consultoapp.ui.features.dashboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardBannerSlider
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardCategoryList
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardSearchBar
import com.ratanapps.consultoapp.ui.features.dashboard.component.DashboardTopBar

@Composable
fun DashboardScreen(modifier: Modifier = Modifier) {

    val categoryList = listOf<String>(
        "Dentist", "Therapist", "Surgeons", "Dermatologist", "Gyancologist", "Oncologist", "Pathologist","Pshychologist"
    )

    Scaffold(modifier = modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 7.dp),topBar = {
        DashboardTopBar(modifier)
    }) { innerPadding ->

        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Spacer(modifier = Modifier.height(15.dp))
            DashboardSearchBar()

            Spacer(modifier = Modifier.height(15.dp))

            DashboardBannerSlider()

            Spacer(modifier = Modifier.height(15.dp))

            DashboardCategoryList(modifier = modifier, categoryList)


        }

       /* Box(modifier = modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
            Text(text = "Dashboard Screen")
        }*/
    }
}