package com.ratanapps.consultoapp.domain.usecase

import com.ratanapps.consultoapp.domain.repo.AppRepository
import javax.inject.Inject

class NotificationUseCase @Inject constructor(val appRepository: AppRepository) {

    suspend operator fun invoke() = appRepository.getNotification()

}