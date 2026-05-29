package com.ratanapps.consultoapp.data.mapper

import com.ratanapps.consultoapp.data.remote.dto.NotificationDto
import com.ratanapps.consultoapp.domain.model.Notification

fun NotificationDto.toNotification(): Notification {
    return Notification(
        id = id,
        title = title,
        message = subtitle,
        timestamp = timestamp
    )
}