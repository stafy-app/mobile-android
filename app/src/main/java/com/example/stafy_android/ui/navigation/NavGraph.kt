package com.example.stafy_android.ui.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.stafy_android.ui.screens.*
import com.example.stafy_android.ui.theme.LightSecondary500
import com.example.stafy_android.ui.theme.LightSecondary50
import com.example.stafy_android.ui.theme.Primary500
import com.example.stafy_android.ui.theme.White
import com.example.stafy_android.util.TokenManager
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.Color

sealed class Screen(
    val route: String,
    val title: String = "",
    val pageTitle: String = "",
    val icon: ImageVector? = null
) {
    data object Login : Screen("login")
    data object Register : Screen("register")

    data object Dashboard : Screen(
        route = "dashboard",
        title = "Dashboard",
        pageTitle = "Dashboard-ul tău",
        icon = Icons.Default.Dashboard
    )
    data object Attendance : Screen(
        route = "attendance",
        title = "Pontaj",
        pageTitle = "Adaugă-ți Pontajul",
        icon = Icons.Default.DateRange
    )
    data object History : Screen(
        route = "history",
        title = "Istoric",
        pageTitle = "Istoricul tau",
        icon = Icons.Default.History
    )
    data object Profile : Screen(
        route = "profile",
        title = "Profil",
        pageTitle = "Profilul tău",
        icon = Icons.Default.Person
    )
}

val bottomTabItems = listOf(
    Screen.Dashboard,
    Screen.Attendance,
    Screen.History,
    Screen.Profile
)

@Composable
fun NavGraph(
    navController: NavHostController,
    tokenManager: TokenManager,
    isLoggedIn: Boolean = false,
    modifier: Modifier = Modifier
) {
    val startDestination = if (isLoggedIn) Screen.Dashboard.route else Screen.Login.route

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }
        composable(Screen.Register.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            RegisterScreen(
                viewModel = viewModel,
                onRegisterSuccess = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Dashboard.route) {
            val viewModel: DashboardViewModel = hiltViewModel()
            DashboardScreen(viewModel = viewModel)
        }
        composable(Screen.Attendance.route) {
            AttendanceScreen(
                onSaveSuccess = {
                    navController.navigate(Screen.History.route) {
                        popUpTo(Screen.Dashboard.route) { inclusive = false }
                    }
                }
            )
        }
        composable(Screen.History.route) {
            HistoryScreen()
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onLogout = {
                    kotlinx.coroutines.MainScope().launch {
                        tokenManager.clearToken()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                }
            )
        }
    }
}

@Composable
fun StafyBottomNavigationBar(navController: NavHostController) {
    NavigationBar(
        containerColor = White,
        tonalElevation = 2.dp
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination

        bottomTabItems.forEach { screen ->
            val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route } == true

            NavigationBarItem(
                icon = {
                    screen.icon?.let {
                        Icon(
                            imageVector = it,
                            contentDescription = screen.title,
                            tint = if (isSelected) Primary500 else LightSecondary500
                        )
                    }
                },
                selected = isSelected,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}
