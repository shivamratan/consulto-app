package com.ratanapps.consultoapp.ui.features.chatdetail.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

data class ChatMessageDetail(
    val id: Int,
    val text: String,
    val isFromMe: Boolean,
    val time: String
)

@HiltViewModel
class ChatDetailViewModel @Inject constructor() : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessageDetail>>(emptyList())
    val messages: StateFlow<List<ChatMessageDetail>> = _messages

    init {
        _messages.value = listOf(
            ChatMessageDetail(1, "Rorem ipsum dolor sit adipiscing elit.", false, "12:50"),
            ChatMessageDetail(2, "Rorem ipsum dolor sit adipiscing elit.", true, "12:51"),
            ChatMessageDetail(3, "Rorem ipsum dolor sit adipiscing elit.", false, "12:52"),
            ChatMessageDetail(4, "Rorem ipsum dolor sit adipiscing elit.", true, "12:53"),
            ChatMessageDetail(5, "Rorem adipiscing elit.", true, "12:54"),
            ChatMessageDetail(6, "Rorem ipsum dolor sit adipiscing elit.", false, "12:55"),
            ChatMessageDetail(7, "Rorem ipsum dolor sit adipiscing elit.", true, "12:56"),
            ChatMessageDetail(8, "Rorem ipsum dolor sit adipiscing elit.", false, "12:57")
        )
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return
        val newMessage = ChatMessageDetail(
            id = (_messages.value.maxOfOrNull { it.id } ?: 0) + 1,
            text = text,
            isFromMe = true,
            time = "12:58" // Mock time for simplicity
        )
        _messages.value = _messages.value + newMessage
    }
}
