package com.vego.delibery.features.user.di

import com.vego.delibery.core.di.AppContainer
import com.vego.delibery.features.user.domain.usecases.UserLoginUseCase
import com.vego.delibery.features.user.domain.usecases.UserRegisterUseCase
import com.vego.delibery.features.user.presentation.viewmodels.LoginViewModelFactory
import com.vego.delibery.features.user.presentation.viewmodels.RegisterViewModelFactory

class UserModule(
    private val appContainer: AppContainer
) {
    fun provideUserLoginUseCase(): UserLoginUseCase {
        return UserLoginUseCase(appContainer.userRepository)
    }

    fun provideUserRegisterUseCase(): UserRegisterUseCase {
        return UserRegisterUseCase(appContainer.userRepository)
    }

    fun provideUserViewModelFactory(): LoginViewModelFactory {
        return LoginViewModelFactory(
            provideUserLoginUseCase()
        )
    }

    fun provideRegisterViewModelFactory(): RegisterViewModelFactory {
        return RegisterViewModelFactory(
            provideUserRegisterUseCase()
        )
    }
}