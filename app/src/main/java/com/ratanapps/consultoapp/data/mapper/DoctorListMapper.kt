package com.ratanapps.consultoapp.data.mapper

import com.ratanapps.consultoapp.data.remote.dto.DoctorDto
import com.ratanapps.consultoapp.domain.model.Doctor

fun DoctorDto.toDoctor(): Doctor {
    return Doctor(
        id = id,
        name = name,
        speciality = speciality,
        experience = experience,
        rating = rating,
        profileImageUrl = profileImageUrl,
        clinicLocation = clinicLocation
    )
}