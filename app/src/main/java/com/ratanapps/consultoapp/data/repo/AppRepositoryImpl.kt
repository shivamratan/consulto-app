package com.ratanapps.consultoapp.data.repo

import com.ratanapps.consultoapp.data.mapper.toBooking
import com.ratanapps.consultoapp.data.mapper.toDoctor
import com.ratanapps.consultoapp.data.remote.ApiService
import com.ratanapps.consultoapp.domain.model.Booking
import com.ratanapps.consultoapp.domain.model.Doctor
import com.ratanapps.consultoapp.domain.repo.AppRepository
import jakarta.inject.Inject

class AppRepositoryImpl @Inject constructor(val apiService: ApiService): AppRepository {

    override suspend fun getDoctorList(): List<Doctor> {
        return apiService
            .getDoctorList()
            .map { doctorDto ->
                doctorDto.toDoctor()
            }
    }

    override suspend fun getBookingList(): List<Booking> {
        return apiService
            .getBookingList()
            .map { bookingDto ->
                bookingDto.toBooking()
            }
    }

}