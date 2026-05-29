package com.ratanapps.consultoapp.ui.features.notification

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ratanapps.consultoapp.R
import com.ratanapps.consultoapp.ui.features.notification.component.EmptyNotificationListContent
import com.ratanapps.consultoapp.ui.features.notification.component.LoadingOverlay
import com.ratanapps.consultoapp.ui.features.notification.component.NotificationListContent
import com.ratanapps.consultoapp.ui.features.notification.component.NotificationTopBar
import com.ratanapps.consultoapp.ui.features.notification.viewmodel.NotificationUIState
import com.ratanapps.consultoapp.ui.features.notification.viewmodel.NotificationViewModel
import com.ratanapps.consultoapp.utils.AppUtils

@Composable
fun NotificationScreen(
    modifier: Modifier = Modifier,
    viewModel: NotificationViewModel = hiltViewModel(),
    onNotificationItemClicked : (String) -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    val notificationUIState by viewModel.notificationsUIState.collectAsState()
    val context = LocalContext.current

    NotificationSideEffect(notificationUIState, context)

    if (notificationUIState.isLoading) {
        LoadingOverlay()
    } else {
        if (notificationUIState.isSuccess) {
            Scaffold(
                topBar = {
                    NotificationTopBar(onBackClick = { onBackClick.invoke() })
                }
            ) { innerPadding ->
                Box(modifier = modifier.padding(innerPadding)) {
                    if (notificationUIState.notifications.isEmpty()) {
                        EmptyNotificationListContent(modifier = modifier)
                    } else {
                        NotificationListContent(
                            modifier = modifier,
                            notificationUIState = notificationUIState,
                            onNotificationItemClicked = { text ->
                                onNotificationItemClicked.invoke(text)
                            }
                        )
                    }
                }
            }
        }
    }

}

@Composable
fun NotificationSideEffect(notificationUIState: NotificationUIState, context: Context) {
    LaunchedEffect(notificationUIState.isFailure) {
        if (notificationUIState.isFailure) {
            AppUtils.showLongToast(context,
                notificationUIState.error
                    ?: context.getString(R.string.something_went_wrong)
            )
        }
    }
}
