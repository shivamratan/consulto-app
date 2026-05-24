package com.ratanapps.consultoapp.ui.features.chatdetail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ratanapps.consultoapp.ui.features.chatdetail.component.ChatBubble
import com.ratanapps.consultoapp.ui.features.chatdetail.component.ChatDetailTopBar
import com.ratanapps.consultoapp.ui.features.chatdetail.component.ChatInputBar
import com.ratanapps.consultoapp.ui.features.chatdetail.viewmodel.ChatDetailViewModel

@Composable
fun ChatDetailScreen(
    name: String = "Dr. Upul",
    onBackClick: () -> Unit = {},
    viewModel: ChatDetailViewModel = hiltViewModel()
) {
    val messages by viewModel.messages.collectAsState()

    Scaffold(
        topBar = {
            ChatDetailTopBar(
                name = name,
                onBackClick = onBackClick
            )
        },
        bottomBar = {
            ChatInputBar(onSendMessage = { text ->
                viewModel.sendMessage(text)
            })
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            items(messages) { message ->
                ChatBubble(message = message)
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ChatDetailScreenPreview() {
    ChatDetailScreen()
}
