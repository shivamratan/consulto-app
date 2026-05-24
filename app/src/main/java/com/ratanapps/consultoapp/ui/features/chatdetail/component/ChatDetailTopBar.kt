package com.ratanapps.consultoapp.ui.features.chatdetail.component

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ChatDetailTopBar(
    name: String,
    onBackClick: () -> Unit,
    onCallClick: () -> Unit = {},
    onVideoClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                contentDescription = "Back",
                modifier = Modifier.size(24.dp)
            )
        }
        
        Text(
            text = name,
            modifier = Modifier.weight(1f),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4392A4)
        )

        IconButton(onClick = onCallClick) {
            Icon(
                imageVector = Icons.Outlined.Call,
                contentDescription = "Call",
                modifier = Modifier.size(24.dp)
            )
        }

        IconButton(onClick = onVideoClick) {
            Icon(
                imageVector = Icons.Outlined.Videocam,
                contentDescription = "Video Call",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
