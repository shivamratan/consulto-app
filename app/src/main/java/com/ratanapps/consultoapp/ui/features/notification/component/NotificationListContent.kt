package com.ratanapps.consultoapp.ui.features.notification.component

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ratanapps.consultoapp.ui.features.notification.viewmodel.NotificationUIState

@Composable
fun NotificationListContent(
    modifier: Modifier = Modifier,
    notificationUIState: NotificationUIState,
    onNotificationItemClicked: (String) -> Unit = {},
) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(notificationUIState.notifications) { notification ->
                NotificationItem(
                    modifier = modifier,
                    notification = notification,
                    onNotificationItemClicked = { text ->
                        onNotificationItemClicked.invoke(text)
                    }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
}