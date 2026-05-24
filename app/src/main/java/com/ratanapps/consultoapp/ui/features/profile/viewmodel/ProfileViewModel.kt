package com.ratanapps.consultoapp.ui.features.profile.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

data class UserProfile(
    val name: String,
    val imageUrl: String
)

@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {
    private val _userProfile = MutableStateFlow(UserProfile("John Doe William", ""))
    val userProfile: StateFlow<UserProfile> = _userProfile
}
