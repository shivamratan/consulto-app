package com.ratanapps.consultoapp.ui.features.doctorlist.component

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ratanapps.consultoapp.R
import com.ratanapps.consultoapp.domain.model.Doctor
import com.ratanapps.consultoapp.ui.utils.ComposeUtils

@Composable
fun DoctorListContent(
    modifier: Modifier = Modifier,
    doctorList: List<Doctor>,
    onDoctorClick: (Doctor) -> Unit
   ) {

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        LazyColumn(modifier = modifier.padding(5.dp)) {
            items(doctorList.size) { index ->
                DoctorListItem(
                    modifier = modifier,
                    doctor = doctorList[index],
                    onDoctorClick = { onDoctorClick(doctorList[index]) }
                )
            }
        }
    }
}

@Composable
fun DoctorListItem(modifier: Modifier, doctor: Doctor, onDoctorClick: (Doctor) -> Unit) {
    Card(modifier = modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 5.dp),
        onClick = { onDoctorClick(doctor) },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = doctor.profileImageUrl,
                placeholder = painterResource(R.drawable.profile_avatar),
                error = painterResource(R.drawable.profile_avatar),
                contentDescription = "Doctor Profile Image",
                modifier = modifier.size(50.dp).padding(5.dp).clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = modifier.width(10.dp))

            Column {
                Row() {
                    Text(text= doctor.name, fontWeight = FontWeight.Bold)
                    ComposeUtils.WidthSpacer(10.dp)
                    Text(text = doctor.rating.toString())
                }

                ComposeUtils.HeightSpacer(10.dp)
                Text(text = doctor.speciality)
            }

        }
    }

}



