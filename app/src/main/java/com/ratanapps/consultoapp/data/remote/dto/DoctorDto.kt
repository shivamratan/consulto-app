package com.ratanapps.consultoapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class DoctorDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("speciality")
    val speciality: String,
    @SerializedName("experience")
    val experience: Int,
    @SerializedName("rating")
    val rating: Double,
    @SerializedName("profileImageUrl")
    val profileImageUrl: String,
    @SerializedName("clinicLocation")
    val clinicLocation: String
)