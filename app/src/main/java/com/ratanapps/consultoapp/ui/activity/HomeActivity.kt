package com.ratanapps.consultoapp.ui.activity

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.google.firebase.messaging.FirebaseMessaging
import com.ratanapps.consultoapp.ui.HomeViewModel
import com.ratanapps.consultoapp.ui.navigation.NavGraph
import com.ratanapps.consultoapp.ui.theme.ConsultoAppTheme
import com.ratanapps.consultoapp.utils.AppUtils
import com.ratanapps.consultoapp.utils.FCMConstant
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class HomeActivity : ComponentActivity() {

    val homeActivityViewModel: HomeViewModel by viewModels()

    // Declare the launcher at the top of your Activity/Fragment:
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { isGranted: Boolean ->
        if (isGranted) {
            // FCM SDK (and your app) can post notifications.
            AppUtils.showShortToast(this, "Notification Permission Granted")
        } else {
            AppUtils.showShortToast(this, "Notification Permission NOT Granted")
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        splashScreen.setKeepOnScreenCondition { homeActivityViewModel.isLoading.value }

        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (!task.isSuccessful) {
                Log.w("HomeActivity", "Fetching FCM registration token failed", task.exception)
                return@addOnCompleteListener
            }

            // Get new FCM registration token
            val token = task.result
            Log.d("HomeActivity", "Firebase Token: $token")
        }

        val redirectionSource = intent.getStringExtra(FCMConstant.FCM_SOURCE_NAV_KEY) ?: ""
        var redirectionValue: String? = null
        if (redirectionSource.equals(FCMConstant.FCM_SOURCE_NAV_VALUE)) {
            redirectionValue = intent.getStringExtra(FCMConstant.FCM_NOTIFICATION_REDIRECTION_KEY) ?: ""

            Log.e("HomeActivity", "Redirection Source: $redirectionSource")
        }

        Log.e("HomeActivity", "Redirection Value: $redirectionValue")

        enableEdgeToEdge()
        setContent {

            val isDark by homeActivityViewModel.isDark

            ConsultoAppTheme(darkTheme = isDark) {
                val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        modifier = Modifier,
                        activityViewModel = homeActivityViewModel,
                        redirectionValue = redirectionValue
                    )
            }
        }

        askNotificationPermission()
    }

    private fun askNotificationPermission() {
        // This is only necessary for API Level > 33 (TIRAMISU)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
                PackageManager.PERMISSION_GRANTED
            ) {
                // FCM SDK (and your app) can post notifications.
            } else {
                // Directly ask for the permission
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }
}
