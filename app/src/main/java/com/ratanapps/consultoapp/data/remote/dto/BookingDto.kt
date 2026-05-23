package com.ratanapps.consultoapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class BookingDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("doctorId")
    val doctorId: Int,
    @SerializedName("patientId")
    val patientId: Int,
    @SerializedName("patientName")
    val patientName: String,
    @SerializedName("doctorName")
    val doctorName: String,
    @SerializedName("date")
    val date: String,
    @SerializedName("time")
    val time: String,
    @SerializedName("status")
    val status: String
)
