package com.ratanapps.consultoapp.ui.features.notification.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ratanapps.consultoapp.domain.model.Notification
import com.ratanapps.consultoapp.domain.usecase.NotificationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotificationViewModel @Inject constructor(val notificationUseCase: NotificationUseCase): ViewModel() {
    private val _notificationsUIState = MutableStateFlow<NotificationUIState>(NotificationUIState())
    val notificationsUIState: StateFlow<NotificationUIState> = _notificationsUIState

    init {
        fetchNotifications()
    }

    fun fetchNotifications() {
        viewModelScope.launch {
            _notificationsUIState.value = _notificationsUIState.value.copy(
                isLoading = true
            )
            try {
                val notificationList = notificationUseCase.invoke()
                _notificationsUIState.value = _notificationsUIState.value.copy(
                    notifications = notificationList,
                    isLoading = false,
                    isSuccess = true
                )
            } catch (exception: Exception) {
                _notificationsUIState.value = _notificationsUIState.value.copy(
                    isLoading = false,
                    isSuccess = false,
                    isFailure = true,
                    error = exception.message ?: "Something went wrong"
                )
            }
        }
    }

}

data class NotificationUIState(
    val notifications: List<Notification> = emptyList(),
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val isFailure: Boolean = false,
    val error: String? = null
)
