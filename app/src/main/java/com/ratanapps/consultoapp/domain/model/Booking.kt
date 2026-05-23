package com.ratanapps.consultoapp.domain.model

data class Booking(
    val id: Int,
    val doctorId: Int,
    val patientId: Int,
    val patientName: String,
    val doctorName: String,
    val date: String,
    val time: String,
    val status: String
)
