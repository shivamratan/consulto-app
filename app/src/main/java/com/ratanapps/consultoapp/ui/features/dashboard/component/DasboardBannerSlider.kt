package com.ratanapps.consultoapp.ui.features.dashboard.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun DashboardBannerSlider() {
    val bannerItems: List<@Composable () -> Unit> = listOf(
        { DashboardBannerItem(
            title = "Medical Center 1",
            description = "Yorem ipsum dolor sit amet, consectetur adipiscing elit. Nunc vulputate libero et velit interdum, ac aliquet odio mattis.",
            color = Color(0xFF6650A4)
         )
        },
        { DashboardBannerItem(
            title = "Medical Center 2",
            description = "Yorem ipsum dolor sit amet, consectetur adipiscing elit. Nunc vulputate libero et velit interdum, ac aliquet odio mattis.",
            color = Color(0xFF7D5260)
          )
        },
        { DashboardBannerItem(
            title = "Medical Center 3",
            description =  "Yorem ipsum dolor sit amet, consectetur adipiscing elit. Nunc vulputate libero et velit interdum, ac aliquet odio mattis."
            , color = Color(0xFF00695C)
          )
        }
    )

    val pagerState = rememberPagerState(pageCount = { bannerItems.size })

    HorizontalPager(state = pagerState, modifier = Modifier.fillMaxWidth().height(180.dp)) { page ->
        bannerItems[page]()
    }

    Spacer(modifier = Modifier.height(12.dp))

    BannerCircularIndicator(bannerSize = bannerItems.size, pagerState = pagerState)
}

@Composable
fun BannerCircularIndicator(bannerSize: Int, pagerState: PagerState) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {

        repeat(bannerSize) { index ->

            val color =
                if (pagerState.currentPage == index)
                    Color.Black
                else
                    Color.LightGray

            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

@Composable
fun DashboardBannerItem(title: String, description: String, color: Color) {
    Box(modifier = Modifier.fillMaxSize().padding(5.dp).clip(RoundedCornerShape(15.dp)).background(color)) {
        Row() {
            Column(modifier = Modifier.fillMaxWidth(0.6f).padding(10.dp)) {
                Text(text = title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(modifier = Modifier.height(10.dp))
                Text( text = description, fontSize = 12.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.width(35.dp))

            Row(modifier = Modifier.fillMaxHeight().align(Alignment.Bottom)) {
                Image(
                    painterResource(R.drawable.nurseimg),
                    contentDescription = "Banner Image",
                    modifier = Modifier.fillMaxSize()
                )
            }

        }
    }
}