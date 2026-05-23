package com.ratanapps.consultoapp.domain.usecase

import com.ratanapps.consultoapp.domain.repo.AppRepository
import javax.inject.Inject

class BookingListUsecase @Inject constructor(val appRepository: AppRepository) {

    suspend fun getBookingList() = appRepository.getBookingList()

}