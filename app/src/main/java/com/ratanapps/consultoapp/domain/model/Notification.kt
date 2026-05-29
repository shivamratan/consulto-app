package com.ratanapps.consultoapp.domain.model

data class Notification(
    val id: Int,
    val title: String,
    val message: String,
    val timestamp: Long,
    val isRead: Boolean = false
)
