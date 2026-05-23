package com.ratanapps.consultoapp.ui.features.dashboard.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
fun DashboardDoctorTile(modifier: Modifier = Modifier, onSeeAllClicked: () -> Unit) {
    Box(modifier = modifier.fillMaxWidth()) {
        Column() {
            Row(modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {

                Text(text = "All Doctors", fontSize = 20.sp, color = Color.Black)
                TextButton(onClick = onSeeAllClicked) {
                    Text(text = "See All", fontSize = 13.sp, color = Color.Blue)
                }

            }

            Spacer(modifier= Modifier.height(20.dp))

           Box(modifier = modifier) {
               Row(modifier = modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 5.dp)) {
                   Image(
                       painterResource(R.drawable.nurseimg),
                       contentDescription = "Banner Image",
                       modifier = Modifier.fillMaxWidth(0.25f)
                   )

                   Spacer(modifier = Modifier.width(10.dp))

                   Column(modifier = modifier.fillMaxWidth()) {
                       Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                           Text(text= "Dr. Pawan", fontSize = 18.sp)
                           IconButton(onClick = {}) {
                               Icon(
                                   imageVector = Icons.Outlined.AccessTime,
                                   contentDescription = "Favourite",
                                   modifier = Modifier.height(20.dp).width(20.dp)
                               )
                           }
                       }

                       Spacer(modifier = Modifier.height(20.dp))

                       Text(text = "Jorem ipsum dolor, consectetur adipiscing elit. Nunc v libero et velit interdum, ac  mattis.")

                       Spacer(modifier = Modifier.height(20.dp))

                       Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                           Button(modifier = modifier.clip(RoundedCornerShape(12.dp)), onClick = {}) {
                               Text(modifier = modifier.padding(horizontal = 20.dp, vertical = 5.dp), text = "Book")
                           }

                           Row(verticalAlignment = Alignment.CenterVertically) {
                               IconButton(onClick = {}) {
                                   Icon(
                                       imageVector = Icons.Outlined.Star,
                                       contentDescription = "Favourite",
                                       modifier = Modifier.height(20.dp).width(20.dp)
                                   )
                               }
                               Spacer(modifier = Modifier.width(2.dp))
                               Text(text = "5.0", fontWeight = FontWeight.Bold)
                           }
                       }
                   }
               }
           }
        }
    }
}