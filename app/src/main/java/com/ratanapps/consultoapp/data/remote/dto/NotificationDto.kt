package com.ratanapps.consultoapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class NotificationDto(

    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("subtitle")
    val subtitle: String,

    @SerializedName("timestamp")
    val timestamp: String
)