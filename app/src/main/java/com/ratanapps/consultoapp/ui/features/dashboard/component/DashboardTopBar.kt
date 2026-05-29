package com.ratanapps.consultoapp.ui.features.dashboard.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ratanapps.consultoapp.R


@Composable
fun DashboardTopBar(
    modifier: Modifier,
    onNotificationClick: () -> Unit = {}
) {
    Row(modifier = modifier.fillMaxWidth().padding(vertical = 15.dp)) {
        Image(
            painter = painterResource(R.drawable.profile_avatar),
            modifier =modifier.size(50.dp).clip(CircleShape).border(2.dp, Color.Gray, CircleShape),
            contentDescription = "Profile Image",
        )

        Spacer(modifier = Modifier.width(10.dp))

        Column {
            Text(text = "Hi, Welcome Black", modifier = modifier, color = Color.LightGray, fontSize = 12.sp)
           // Spacer(modifier = Modifier.height(2.dp))
            Text(text = "Joe Doe William", modifier = modifier, fontWeight = FontWeight.Bold, color = Color.Black)
        }


        Column(modifier = modifier.fillMaxWidth()) {
            IconButton(modifier = Modifier.align(Alignment.End),
                onClick = {
                    onNotificationClick.invoke()
                }) {
                Icon(
                    modifier = Modifier.size(27.dp),
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notification",
                    tint = Color.Black
                )
            }
        }

    }
}