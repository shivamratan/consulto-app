package com.ratanapps.consultoapp.ui.features.notification.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ratanapps.consultoapp.domain.model.Notification
import com.ratanapps.consultoapp.ui.utils.ComposeUtils.HeightSpacer
import com.ratanapps.consultoapp.ui.utils.ComposeUtils.WidthSpacer

@Composable
fun NotificationItem(
    modifier: Modifier = Modifier,
    notification: Notification? = null,
    onNotificationItemClicked: (String) -> Unit = {}
) {
    Card(
        modifier = modifier.fillMaxWidth().padding(5.dp),
        onClick = { onNotificationItemClicked.invoke("${notification?.title ?: ""} clicked") },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF7F9FA))
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.NotificationsNone,
                    contentDescription = null,
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp)
                )
            }

            WidthSpacer(16.dp)

            Column(
                modifier = modifier.weight(1f)
            ) {
                Text(
                    text = notification?.title ?: "",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                HeightSpacer(dpSpace = 8.dp)
                Text(
                    text = notification?.message ?: "",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    maxLines = 2
                )
                HeightSpacer(dpSpace = 8.dp)
                Text(
                    text = notification?.timestamp ?: "", // Hardcoded as per image or you can format notification.timestamp
                    fontSize = 10.sp,
                    color = Color.LightGray
                )
            }
        }
    }
}
