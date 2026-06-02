package com.ratanapps.consultoapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import com.ratanapps.auth.ui.navigation.AuthRoutes
import com.ratanapps.auth.ui.navigation.authNavGraph
import com.ratanapps.consultoapp.ui.HomeViewModel
import com.ratanapps.consultoapp.ui.features.home.HomeScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    activityViewModel: HomeViewModel,
    redirectionValue: String?
) {

    val currentUser = FirebaseAuth.getInstance().currentUser
    val startDestination = if (currentUser != null) {
        "home"
    } else {
        "login"
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable("home") {
            HomeScreen(modifier = modifier, activityViewModel, redirectionValue) {
                activityViewModel.logout()
                navController.navigate("login") {
                    popUpTo("home") {
                        inclusive = true
                    }
                }
            }
           /* Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(modifier = modifier.fillMaxSize()) {
                    Text(text = "Welcome to ConsultoApp")
                    Spacer(modifier = Modifier.height(10.dp))

                    Button(onClick = {
                        activityViewModel.logout()
                        navController.navigate("login") {
                            popUpTo("home") {
                                inclusive = true
                            }
                        }
                    }) {
                        Text(text = "Logout")
                    }
                }

            }*/
        }

        authNavGraph(
            navController = navController,
            onLoginSuccess = {
                navController.navigate("home") {
                    popUpTo(AuthRoutes.LOGIN) {
                        inclusive = true
                    }
                }

            },
            onGoogleSignupSuccess = {
                navController.navigate("home") {
                    popUpTo(AuthRoutes.SIGNUP) {
                        inclusive = true
                    }
                }
            }
        )
    }
}
