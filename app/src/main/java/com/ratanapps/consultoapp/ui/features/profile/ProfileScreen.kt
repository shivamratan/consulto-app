package com.ratanapps.consultoapp.ui.features.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ratanapps.consultoapp.ui.features.profile.component.ProfileHeader
import com.ratanapps.consultoapp.ui.features.profile.component.ProfileOptionItem
import com.ratanapps.consultoapp.ui.features.profile.component.ProfileTopbar
import com.ratanapps.consultoapp.ui.features.profile.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    val userProfile by viewModel.userProfile.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        topBar = { ProfileTopbar { onBackClick.invoke() }}
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            item {
                ProfileHeader(
                    name = userProfile.name,
                    imageUrl = userProfile.imageUrl
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                ProfileOptionItem(
                    icon = Icons.Outlined.History,
                    title = "History",
                    onClick = { /* Handle History click */ }
                )
            }

            item {
                ProfileOptionItem(
                    icon = Icons.Outlined.Person,
                    title = "Personal Details",
                    onClick = { /* Handle Personal Details click */ }
                )
            }

            item {
                ProfileOptionItem(
                    icon = Icons.Outlined.LocationOn,
                    title = "Location",
                    onClick = { /* Handle Location click */ }
                )
            }

            item {
                ProfileOptionItem(
                    icon = Icons.Default.AccountBalanceWallet,
                    title = "Payment Method",
                    onClick = { /* Handle Payment Method click */ }
                )
            }

            item {
                ProfileOptionItem(
                    icon = Icons.Default.Settings,
                    title = "Settings",
                    onClick = { /* Handle Settings click */ }
                )
            }

            item {
                ProfileOptionItem(
                    icon = Icons.AutoMirrored.Outlined.HelpOutline,
                    title = "Help",
                    onClick = { /* Handle Help click */ }
                )
            }

            item {
                ProfileOptionItem(
                    icon = Icons.AutoMirrored.Filled.Logout,
                    title = "Logout",
                    onClick = onLogoutClick,
                    showChevron = false
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    ProfileScreen()
}