package com.ratanapps.consultoapp.ui.features.dashboard.component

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardCategoryList(modifier: Modifier = Modifier, categoryList: List<String>) {
    Box(modifier = modifier.fillMaxWidth()) {
        Column() {
            Row(modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {

                Text(text = "Categories", fontSize = 20.sp, color = Color.Black)
                Text(text = "See All", fontSize = 13.sp, color = Color.Gray)

            }

            Spacer(modifier= Modifier.height(20.dp))

            LazyRow(modifier = Modifier.fillMaxWidth()) {
                items(categoryList.size) { index ->
                    DashboardCategoryItem(modifier, categoryList[index])
                    Spacer(modifier = Modifier.width(10.dp))
                }
            }
        }
    }
}

@Composable
fun DashboardCategoryItem(modifier: Modifier, category: String) {
    Box(modifier = modifier.clip(RoundedCornerShape(12.dp)).background(color = Color(0x7f7BC1B7))) {
        Text(text = category, fontWeight = FontWeight.Bold, modifier= modifier.padding(horizontal = 20.dp, vertical = 15.dp))
    }
}