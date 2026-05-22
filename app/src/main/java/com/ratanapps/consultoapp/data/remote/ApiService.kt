package com.ratanapps.consultoapp.data.remote

import com.ratanapps.consultoapp.domain.model.Doctor
import retrofit2.http.GET

interface ApiService {

    @GET("doctor-list.json")
    suspend fun getDoctorList(): List<Doctor>

}
