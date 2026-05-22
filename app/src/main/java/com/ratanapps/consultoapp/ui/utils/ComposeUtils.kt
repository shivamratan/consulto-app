package com.ratanapps.consultoapp.ui.utils

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

object ComposeUtils {
    // Jetpack Compose related utility functions


    @Composable
    fun WidthSpacer(dpSpace: Dp) {
        Spacer(modifier = Modifier.width(dpSpace))
    }

    @Composable
    fun HeightSpacer(dpSpace: Dp) {
        Spacer(modifier = Modifier.height(dpSpace))
    }
}
