package com.ratanapps.consultoapp.ui.features.home

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ratanapps.consultoapp.ui.HomeViewModel
import com.ratanapps.consultoapp.ui.features.booking.BookingListScreen
import com.ratanapps.consultoapp.ui.features.booking.viewmodel.BookingListViewModel
import com.ratanapps.consultoapp.ui.features.chat.ChatScreen
import com.ratanapps.consultoapp.ui.features.chat.viewmodel.ChatViewModel
import com.ratanapps.consultoapp.ui.features.chatdetail.ChatDetailScreen
import com.ratanapps.consultoapp.ui.features.common.ConsultoAlertDialog
import com.ratanapps.consultoapp.ui.features.dashboard.DashboardScreen
import com.ratanapps.consultoapp.ui.features.doctorlist.DoctorListScreen
import com.ratanapps.consultoapp.ui.features.doctorlist.viewmodel.DoctorListViewModel
import com.ratanapps.consultoapp.ui.features.home.component.HomeBottomBar
import com.ratanapps.consultoapp.ui.features.home.component.HomeFab
import com.ratanapps.consultoapp.ui.features.home.component.HomeNavDrawerSheet
import com.ratanapps.consultoapp.ui.features.home.component.HomeTopAppBar
import com.ratanapps.consultoapp.ui.features.home.navigation.HomeRoute
import com.ratanapps.consultoapp.ui.features.notification.NotificationScreen
import com.ratanapps.consultoapp.ui.features.notification.viewmodel.NotificationViewModel
import com.ratanapps.consultoapp.ui.features.profile.ProfileScreen
import com.ratanapps.consultoapp.utils.AppUtils
import com.ratanapps.consultoapp.utils.FCMConstant.FCM_REDIRECT_BOOKING_LIST
import com.ratanapps.consultoapp.utils.FCMConstant.FCM_REDIRECT_CHAT
import com.ratanapps.consultoapp.utils.FCMConstant.FCM_REDIRECT_HOME
import com.ratanapps.consultoapp.utils.FCMConstant.FCM_REDIRECT_NOTIFICATION
import com.ratanapps.consultoapp.utils.FCMConstant.FCM_REDIRECT_PROFILE
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(modifier: Modifier = Modifier, activityViewModel: HomeViewModel, redirectionValue: String?, onLogoutClicked: ()->Unit = {}) {

    val bottomBarNavController: NavHostController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    val navBackStackEntry by bottomBarNavController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route
    var startDestination = HomeRoute.DASHBOARD

    if (redirectionValue != null) {
        startDestination = when(redirectionValue) {
            FCM_REDIRECT_HOME -> HomeRoute.DASHBOARD
            FCM_REDIRECT_BOOKING_LIST -> HomeRoute.BOOKING
            FCM_REDIRECT_CHAT -> HomeRoute.CHAT
            FCM_REDIRECT_PROFILE -> HomeRoute.PROFILE
            FCM_REDIRECT_NOTIFICATION -> HomeRoute.NOTIFICATION_LIST
            else -> HomeRoute.DASHBOARD
        }
    }

    ModalNavigationDrawer(modifier = modifier,
        drawerState = drawerState,
        drawerContent = {
            HomeNavDrawerSheet(
                onLogoutClicked = {
                    scope.launch {
                        if (drawerState.isOpen)
                            drawerState.close()
                    }
                    activityViewModel.showLogOutConfirmDialog.value = true
                }
            )
        },
        content = {
            Scaffold(
                modifier = modifier,
                bottomBar = { HomeBottomBar(bottomBarNavController) },
                topBar = { /*HomeTopAppBar(onHamburgerClick = {
                    scope.launch {
                        drawerState.apply {
                            if (isClosed)
                                open()
                            else
                                close()
                        }
                    }
                })*/ },
                floatingActionButton = {
                    if (currentRoute == HomeRoute.DASHBOARD) {
                        HomeFab() {
                            AppUtils.showShortToast(context, "Clicked")
                        }
                    }
                }
            ) { paddingValues ->

                NavHost(
                    navController = bottomBarNavController,
                    startDestination = startDestination,
                    modifier = Modifier.padding(
                        top = paddingValues.calculateTopPadding(),
                        bottom = 0.dp,
                        start = paddingValues.calculateRightPadding(LayoutDirection.Ltr),
                        end = paddingValues.calculateLeftPadding(LayoutDirection.Ltr)),
                    enterTransition = {
                        slideIntoContainer(
                            AnimatedContentTransitionScope.SlideDirection.Left,
                            animationSpec = tween(500)
                        )
                    },
                    exitTransition = {
                        slideOutOfContainer(
                            AnimatedContentTransitionScope.SlideDirection.Left,
                            animationSpec = tween(500)
                        )
                    },
                    popEnterTransition = {
                        slideIntoContainer(
                            AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(500)
                        )
                    },
                    popExitTransition = {
                        slideOutOfContainer(
                            AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(500)
                        )
                    }
                ) {
                    composable(HomeRoute.DASHBOARD) {
                        DashboardScreen(
                            modifier = modifier,
                            onSeeAllClicked = {
                                bottomBarNavController.navigate(HomeRoute.DOCTOR_LIST)
                            },
                            onNotificationClicked = {
                                bottomBarNavController.navigate(HomeRoute.NOTIFICATION_LIST)
                            }
                        )
                    }
                    composable(HomeRoute.BOOKING) {
                        val bookingListViewModel: BookingListViewModel = hiltViewModel()
                        BookingListScreen(
                            modifier = modifier,
                            viewModel = bookingListViewModel,
                            onBookingClick = {
                                AppUtils.showShortToast(context, "Booking Item Clicked")
                            },
                            onBackClick = {
                               // bottomBarNavController.popBackStack()
                            }
                        )
                    }
                    composable(HomeRoute.CHAT) {
                        val chatViewModel: ChatViewModel = hiltViewModel()
                        ChatScreen(
                            viewModel = chatViewModel,
                            onChatClick = { name ->
                                bottomBarNavController.navigate(HomeRoute.CHAT_DETAIL.replace("{name}", name))
                            }
                        )
                    }
                    composable(HomeRoute.CHAT_DETAIL) { backStackEntry ->
                        val name = backStackEntry.arguments?.getString("name") ?: "Dr. Upul"
                        ChatDetailScreen(
                            name = name,
                            onBackClick = { bottomBarNavController.popBackStack() }
                        )
                    }
                    composable(HomeRoute.PROFILE) {
                        ProfileScreen()
                    }
                    composable(HomeRoute.DOCTOR_LIST) {
                        val doctorListViewModel: DoctorListViewModel = hiltViewModel()
                        DoctorListScreen(
                            modifier = modifier,
                            viewModel = doctorListViewModel,
                            onDoctorClick = {
                                AppUtils.showShortToast(context, "Doctor Item Clicked")
                            },
                            onBackClick = {
                                bottomBarNavController.popBackStack()
                            }
                        )
                    }
                    composable(HomeRoute.NOTIFICATION_LIST) {
                        val notificationViewModel: NotificationViewModel = hiltViewModel()
                        NotificationScreen(
                            viewModel = notificationViewModel,
                            onNotificationItemClicked = { text ->
                                AppUtils.showShortToast(context, "$text Item Clicked")
                            },
                            onBackClick = {
                                bottomBarNavController.popBackStack()
                            }
                        )
                    }
                }

                if (activityViewModel.showLogOutConfirmDialog.value) {
                    ConsultoAlertDialog(
                        onDismissRequest = { activityViewModel.showLogOutConfirmDialog.value = false },
                        onConfirmation = {
                            activityViewModel.showLogOutConfirmDialog.value = false
                            onLogoutClicked.invoke()
                        },
                        dialogTitle = "Log out",
                        dialogText = "Are you sure want to logout ?"
                    )
                }

            }
        }
        )

}

/*@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}*/
