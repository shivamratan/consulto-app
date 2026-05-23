package com.ratanapps.consultoapp.domain.model

data class Doctor(
    val id: Int,
    val name: String,
    val speciality: String,
    val experience: Int,
    val rating: Double,
    val profileImageUrl: String,
    val clinicLocation: String
)
