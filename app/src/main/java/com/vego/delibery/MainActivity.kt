package com.vego.delibery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vego.delibery.core.di.AppContainer
import com.vego.delibery.core.navigation.HOME_ROUTE
import com.vego.delibery.core.navigation.LOGIN_ROUTE
import com.vego.delibery.core.navigation.REGISTER_ROUTE
import com.vego.delibery.core.theme.DeliberyTheme
import com.vego.delibery.features.user.di.UserModule
import com.vego.delibery.features.user.presentation.screens.LoginScreen
import com.vego.delibery.features.user.presentation.screens.RegisterScreen
import com.vego.delibery.features.user.presentation.viewmodels.LoginViewModel
import com.vego.delibery.features.user.presentation.viewmodels.RegisterViewModel

class MainActivity : ComponentActivity() {

    private lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContainer = AppContainer(this)
        enableEdgeToEdge()
        setContent {
            DeliberyTheme {
                DeliveryApp(appContainer)
            }
        }
    }
}

@Composable
fun DeliveryApp(appContainer: AppContainer) {
    val navController = rememberNavController()
    val userModule = UserModule(appContainer)

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = LOGIN_ROUTE,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(LOGIN_ROUTE) {
                val viewModel: LoginViewModel =
                    viewModel(factory = userModule.provideUserViewModelFactory())

                LoginScreen(
                    viewModel = viewModel,
                    onClickLogin = {
                        navController.navigate(HOME_ROUTE) {
                            popUpTo(LOGIN_ROUTE) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(REGISTER_ROUTE)
                    }
                )
            }

            composable(REGISTER_ROUTE) {
                val viewModel: RegisterViewModel =
                    viewModel(factory = userModule.provideRegisterViewModelFactory())

                RegisterScreen(
                    viewModel = viewModel,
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
        }
    }
}
