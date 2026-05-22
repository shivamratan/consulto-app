package com.ratanapps.consultoapp.data.repo

import com.ratanapps.consultoapp.domain.model.Doctor
import com.ratanapps.consultoapp.data.remote.ApiService
import com.ratanapps.consultoapp.domain.repo.AppRepository
import jakarta.inject.Inject

class AppRepositoryImpl @Inject constructor(val apiService: ApiService): AppRepository {

    override suspend fun getDoctorList(): List<Doctor> {
        return apiService.getDoctorList()
    }

}