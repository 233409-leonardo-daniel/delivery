package com.vego.delibery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vego.delibery.core.navigation.CUSTOMER_ROUTE
import com.vego.delibery.core.navigation.DELIVERY_ROUTE
import com.vego.delibery.core.navigation.LOGIN_ROUTE
import com.vego.delibery.core.navigation.REGISTER_ROUTE
import com.vego.delibery.core.theme.DeliberyTheme
import com.vego.delibery.features.customer.presentation.screens.CustomerScreen
import com.vego.delibery.features.user.presentation.screens.LoginScreen
import com.vego.delibery.features.user.presentation.screens.RegisterScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DeliberyTheme {
                DeliveryApp()
            }
        }
    }
}

@Composable
fun DeliveryApp() {
    val navController = rememberNavController()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = LOGIN_ROUTE,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(LOGIN_ROUTE) {
                LoginScreen(
                    viewModel = hiltViewModel(),
                    onNavigateToCustomer = {
                        navController.navigate(CUSTOMER_ROUTE) {
                            popUpTo(LOGIN_ROUTE) { inclusive = true }
                        }
                    },
                    onNavigateToDelivery = {
                        navController.navigate(DELIVERY_ROUTE) {
                            popUpTo(LOGIN_ROUTE) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(REGISTER_ROUTE)
                    }
                )
            }

            composable(REGISTER_ROUTE) {
                RegisterScreen(
                    viewModel = hiltViewModel(),
                    onRegisterSuccess = {
                        navController.navigate(LOGIN_ROUTE) {
                            popUpTo(REGISTER_ROUTE) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.navigate(LOGIN_ROUTE) {
                            popUpTo(REGISTER_ROUTE) { inclusive = true }
                        }
                    }
                )
            }

            composable(CUSTOMER_ROUTE) {
                CustomerScreen()
            }

            composable(DELIVERY_ROUTE) {
                // Placeholder screen for the delivery feature
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = "Pantalla del Repartidor")
                }
            }
        }
    }
}
