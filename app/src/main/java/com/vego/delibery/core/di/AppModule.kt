package com.vego.delibery.core.di

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.vego.delibery.BuildConfig
import com.vego.delibery.core.network.DeliveryApi
import com.vego.delibery.features.user.data.repositories.UserRepositoryImp
import com.vego.delibery.features.user.domain.repositories.UserRepository
import com.vego.delibery.features.user.domain.usecases.UserLoginUseCase
import com.vego.delibery.features.user.domain.usecases.UserRegisterUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDeliveryApi(): DeliveryApi {
        val json = Json {
            ignoreUnknownKeys = true
        }

        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(DeliveryApi::class.java)
    }

    // User Providers
    @Provides
    @Singleton
    fun provideUserRepository(api: DeliveryApi): UserRepository {
        return UserRepositoryImp(api)
    }

    @Provides
    @Singleton
    fun provideUserLoginUseCase(repository: UserRepository): UserLoginUseCase {
        return UserLoginUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideUserRegisterUseCase(repository: UserRepository): UserRegisterUseCase {
        return UserRegisterUseCase(repository)
    }
}
