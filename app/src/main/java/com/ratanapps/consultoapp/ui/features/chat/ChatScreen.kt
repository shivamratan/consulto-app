package com.ratanapps.consultoapp.ui.features.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ratanapps.consultoapp.ui.features.chat.component.*
import com.ratanapps.consultoapp.ui.features.chat.viewmodel.ChatViewModel

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    viewModel: ChatViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {},
    onChatClick: (String) -> Unit = {}
) {
    val activeUsers by viewModel.activeUsers.collectAsState()
    val messages by viewModel.messages.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = { ChatTopBar(onBackClick = onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            ChatSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it }
            )
            
            ActiveNowSection(activeUsers = activeUsers)
            
            Spacer(modifier = Modifier.height(8.dp))
            
            MessageListSection(
                messages = messages,
                onChatClick = { chat -> onChatClick(chat.senderName) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatScreenPreview() {
    ChatScreen()
}
