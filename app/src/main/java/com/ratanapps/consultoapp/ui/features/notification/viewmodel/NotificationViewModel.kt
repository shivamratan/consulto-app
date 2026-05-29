package com.ratanapps.consultoapp.ui.features.notification.viewmodel

import androidx.lifecycle.ViewModel
import com.ratanapps.consultoapp.domain.model.Notification
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class NotificationViewModel @Inject constructor(): ViewModel() {
    private val _notifications = MutableStateFlow<List<Notification>>(emptyList())
    val notifications: StateFlow<List<Notification>> = _notifications

    init {

    }

    fun fetchNotifications() {

    }
}
