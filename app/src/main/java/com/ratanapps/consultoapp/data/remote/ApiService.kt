package com.ratanapps.consultoapp.data.remote

import com.ratanapps.consultoapp.data.remote.dto.BookingDto
import com.ratanapps.consultoapp.data.remote.dto.DoctorDto
import com.ratanapps.consultoapp.data.remote.dto.NotificationDto
import retrofit2.http.GET

interface ApiService {

    @GET("doctor-list.json")
    suspend fun getDoctorList(): List<DoctorDto>

    @GET("bookinglist.json")
    suspend fun getBookingList(): List<BookingDto>

    @GET("notification.json")
    suspend fun getNotificationList(): List<NotificationDto>

}
