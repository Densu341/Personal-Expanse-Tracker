package com.example.expansetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.expansetracker.presentation.dashboard.DashboardScreen
import com.example.expansetracker.presentation.transaction.AddEditTransactionScreen
import com.example.expansetracker.presentation.transaction.TransactionHistoryScreen
import com.example.expansetracker.presentation.category.CategoryScreen
import com.example.expansetracker.ui.theme.ExpanseTrackerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExpanseTrackerTheme {
                val navController = rememberNavController()
                
                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = navController.currentDestination?.route == "dashboard",
                                onClick = { navController.navigate("dashboard") },
                                icon = { Icon(Icons.Default.List, contentDescription = "Dashboard") },
                                label = { Text("Dashboard") }
                            )
                            NavigationBarItem(
                                selected = navController.currentDestination?.route == "history",
                                onClick = { navController.navigate("history") },
                                icon = { Icon(Icons.Default.List, contentDescription = "History") },
                                label = { Text("History") }
                            )
                            NavigationBarItem(
                                selected = navController.currentDestination?.route == "categories",
                                onClick = { navController.navigate("categories") },
                                icon = { Icon(Icons.Default.Settings, contentDescription = "Categories") },
                                label = { Text("Categories") }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController, 
                        startDestination = "dashboard",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("dashboard") {
                            DashboardScreen(
                                onNavigateToAddTransaction = {
                                    navController.navigate("add_transaction")
                                }
                            )
                        }
                        composable("history") {
                            TransactionHistoryScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                        composable("add_transaction") {
                            AddEditTransactionScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                        composable("categories") {
                            CategoryScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}