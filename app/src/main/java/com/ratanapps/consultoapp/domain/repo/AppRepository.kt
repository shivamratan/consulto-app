package com.ratanapps.consultoapp.domain.repo

import com.ratanapps.consultoapp.domain.model.Booking
import com.ratanapps.consultoapp.domain.model.Doctor
import com.ratanapps.consultoapp.domain.model.Notification

interface AppRepository {
    suspend fun getDoctorList(): List<Doctor>

    suspend fun getBookingList(): List<Booking>

    suspend fun getNotification(): List<Notification>
}