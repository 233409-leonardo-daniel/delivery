package com.vego.delibery.features.user.navigation

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.vego.delibery.core.navigation.*
import com.vego.delibery.features.user.di.UserModule
import com.vego.delibery.features.user.presentation.screens.LoginScreen
import com.vego.delibery.features.user.presentation.screens.RegisterScreen
import com.vego.delibery.features.user.presentation.viewmodels.LoginViewModel
import com.vego.delibery.features.user.presentation.viewmodels.RegisterViewModel

class UserNavGraph(
    private val userModule: UserModule
) : FeatureNavGraph {

    override fun registerNavGraph(
        navGraphBuilder: NavGraphBuilder,
        navController: NavController
    ) {
        navGraphBuilder.composable(LOGIN_ROUTE) {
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

        navGraphBuilder.composable(REGISTER_ROUTE) {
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
