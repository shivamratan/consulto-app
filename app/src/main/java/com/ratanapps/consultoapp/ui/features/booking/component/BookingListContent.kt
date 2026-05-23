package com.ratanapps.consultoapp.ui.features.booking.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import com.ratanapps.consultoapp.domain.model.Booking
import com.ratanapps.consultoapp.ui.features.common.AlphabetAvatar
import com.ratanapps.consultoapp.ui.utils.ComposeUtils

@Composable
fun BookingListContent(
    modifier: Modifier = Modifier,
    bookingList: List<Booking>,
    onBookingClick: (Booking) -> Unit
   ) {

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        LazyColumn(modifier = modifier.padding(5.dp)) {
            items(bookingList.size) { index ->
                BookingListItem(
                    modifier = modifier,
                    booking = bookingList[index],
                    onBookingClick = { onBookingClick(bookingList[index]) }
                )
            }
        }
    }
}

@Composable
fun BookingListItem(modifier: Modifier, booking: Booking, onBookingClick: (Booking) -> Unit) {
    Card(modifier = modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 5.dp),
        onClick = { onBookingClick(booking) },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(modifier = modifier.fillMaxSize().padding(horizontal = 10.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
            AlphabetAvatar(title = booking.patientName, modifier = Modifier.size(48.dp))

            Spacer(modifier = modifier.width(10.dp))

            Column {

                Text(text= "Meeting with ${booking.doctorName}", fontWeight = FontWeight.Bold)
                ComposeUtils.HeightSpacer(10.dp)
                Text(text = booking.status.toUpperCase(Locale.current), fontWeight =  FontWeight.Bold, color = Color(0xFF388E3C))
                ComposeUtils.HeightSpacer(10.dp)
                Text(text = "${booking.date} ${booking.time}", color = Color.LightGray)
            }

        }
    }

}



