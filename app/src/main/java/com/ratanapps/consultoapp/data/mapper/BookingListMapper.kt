package com.ratanapps.consultoapp.data.mapper

import com.ratanapps.consultoapp.data.remote.dto.BookingDto
import com.ratanapps.consultoapp.domain.model.Booking

fun BookingDto.toBooking(): Booking {
    return Booking(
        id = id,
        doctorId = doctorId,
        patientId = patientId,
        patientName = patientName,
        doctorName = doctorName,
        date = date,
        time = time,
        status = status
    )
}