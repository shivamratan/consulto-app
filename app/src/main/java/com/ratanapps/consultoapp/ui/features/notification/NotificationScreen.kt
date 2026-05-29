package com.ratanapps.consultoapp.ui.features.notification

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ratanapps.consultoapp.ui.features.notification.component.NotificationItem
import com.ratanapps.consultoapp.ui.features.notification.component.NotificationTopBar
import com.ratanapps.consultoapp.ui.features.notification.viewmodel.NotificationViewModel

@Composable
fun NotificationScreen(
    modifier: Modifier = Modifier,
    viewModel: NotificationViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {}
) {
    val notifications by viewModel.notifications.collectAsState()

    Scaffold(
        topBar = {
            NotificationTopBar(onBackClick = { onBackClick.invoke() })
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
            items(notifications) { notification ->
                NotificationItem(notification = notification)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
