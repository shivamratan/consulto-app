package com.ratanapps.consultoapp.ui.features.chat.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

data class ActiveUser(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val isActive: Boolean = false
)

data class ChatMessage(
    val id: Int,
    val senderName: String,
    val lastMessage: String,
    val time: String,
    val imageUrl: String,
    val unreadCount: Int = 0
)

@HiltViewModel
class ChatViewModel @Inject constructor() : ViewModel() {

    private val _activeUsers = MutableStateFlow<List<ActiveUser>>(emptyList())
    val activeUsers: StateFlow<List<ActiveUser>> = _activeUsers

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    init {
        // Mock data matching the image
        _activeUsers.value = listOf(
            ActiveUser(1, "Dr. Upul", "https://randomuser.me/api/portraits/men/1.jpg", true),
            ActiveUser(2, "Dr. Silva", "https://randomuser.me/api/portraits/men/2.jpg", true),
            ActiveUser(3, "Dr. Pawani", "https://randomuser.me/api/portraits/women/1.jpg", true),
            ActiveUser(4, "Dr. Rayan", "https://randomuser.me/api/portraits/men/3.jpg", true),
            ActiveUser(5, "Dr. Emma", "https://randomuser.me/api/portraits/women/2.jpg", true)
        )

        _messages.value = listOf(
            ChatMessage(1, "Dr. Upul", "Worem consectetur adipiscing elit.", "12.50", "https://randomuser.me/api/portraits/men/1.jpg", 2),
            ChatMessage(2, "Dr. Silva", "Worem consectetur adipiscing elit.", "12.50", "https://randomuser.me/api/portraits/men/2.jpg"),
            ChatMessage(3, "Dr. Pawani", "Worem consectetur adipiscing elit.", "12.50", "https://randomuser.me/api/portraits/women/1.jpg"),
            ChatMessage(4, "Dr. Rayan", "Worem consectetur adipiscing elit.", "12.50", "https://randomuser.me/api/portraits/men/3.jpg")
        )
    }
}
