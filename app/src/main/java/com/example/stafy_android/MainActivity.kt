package com.example.stafy_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.stafy_android.ui.navigation.NavGraph
import com.example.stafy_android.ui.navigation.Screen
import com.example.stafy_android.ui.navigation.StafyBottomNavigationBar
import com.example.stafy_android.ui.theme.StafyandroidTheme
import com.example.stafy_android.util.TokenManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var tokenManager: TokenManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StafyandroidTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                val isLoggedIn by tokenManager.token.collectAsState(initial = null)

                val showBottomBar = currentRoute in listOf(
                    Screen.Dashboard.route,
                    Screen.Attendance.route,
                    Screen.History.route,
                    Screen.Profile.route
                )

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) {
                            StafyBottomNavigationBar(navController = navController)
                        }
                    }
                ) { innerPadding ->
                    NavGraph(
                        navController = navController,
                        tokenManager = tokenManager,
                        isLoggedIn = isLoggedIn != null,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
