package com.ratanapps.consultoapp.domain.repo

import com.ratanapps.consultoapp.domain.model.Doctor

interface AppRepository {
    suspend fun getDoctorList(): List<Doctor>
}