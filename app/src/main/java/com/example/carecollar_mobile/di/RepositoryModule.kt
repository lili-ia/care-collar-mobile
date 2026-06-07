package com.example.carecollar_mobile.di

import com.example.carecollar_mobile.data.repository.AuthRepositoryImpl
import com.example.carecollar_mobile.data.repository.CollarRepositoryImpl
import com.example.carecollar_mobile.data.repository.HealthRepositoryImpl
import com.example.carecollar_mobile.data.repository.NotificationRepositoryImpl
import com.example.carecollar_mobile.data.repository.PetRepositoryImpl
import com.example.carecollar_mobile.data.repository.ThresholdRepositoryImpl
import com.example.carecollar_mobile.domain.repository.AuthRepository
import com.example.carecollar_mobile.domain.repository.CollarRepository
import com.example.carecollar_mobile.domain.repository.HealthRepository
import com.example.carecollar_mobile.domain.repository.NotificationRepository
import com.example.carecollar_mobile.domain.repository.PetRepository
import com.example.carecollar_mobile.domain.repository.ThresholdRepository
import com.example.carecollar_mobile.domain.usecase.BindCollarBySerialUseCase
import com.example.carecollar_mobile.domain.usecase.CreatePetUseCase
import com.example.carecollar_mobile.domain.usecase.CreateThresholdUseCase
import com.example.carecollar_mobile.domain.usecase.DeletePetUseCase
import com.example.carecollar_mobile.domain.usecase.DeleteThresholdUseCase
import com.example.carecollar_mobile.domain.usecase.GetHealthHistoryUseCase
import com.example.carecollar_mobile.domain.usecase.GetLatestHealthUseCase
import com.example.carecollar_mobile.domain.usecase.GetNotificationsUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetByIdUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetCollarsUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetThresholdsUseCase
import com.example.carecollar_mobile.domain.usecase.GetPetsUseCase
import com.example.carecollar_mobile.domain.usecase.GetSavedTokenUseCase
import com.example.carecollar_mobile.domain.usecase.LoginUseCase
import com.example.carecollar_mobile.domain.usecase.LogoutUseCase
import com.example.carecollar_mobile.domain.usecase.MarkNotificationReadUseCase
import com.example.carecollar_mobile.domain.usecase.RegisterFcmTokenUseCase
import com.example.carecollar_mobile.domain.usecase.RegisterUseCase
import com.example.carecollar_mobile.domain.usecase.UpdatePetUseCase
import org.koin.dsl.module

val repositoryModule = module {
    // Repositories
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single<PetRepository> { PetRepositoryImpl(get()) }
    single<CollarRepository> { CollarRepositoryImpl(get()) }
    single<HealthRepository> { HealthRepositoryImpl(get()) }
    single<NotificationRepository> { NotificationRepositoryImpl(get()) }
    single<ThresholdRepository> { ThresholdRepositoryImpl(get()) }

    // Auth use cases
    factory { LoginUseCase(get()) }
    factory { RegisterUseCase(get()) }
    factory { GetSavedTokenUseCase(get()) }
    factory { LogoutUseCase(get()) }

    // Pet use cases
    factory { GetPetsUseCase(get()) }
    factory { GetPetByIdUseCase(get()) }
    factory { CreatePetUseCase(get()) }
    factory { UpdatePetUseCase(get()) }
    factory { DeletePetUseCase(get()) }

    // Collar use cases
    factory { GetPetCollarsUseCase(get()) }
    factory { BindCollarBySerialUseCase(get()) }

    // Health use cases
    factory { GetLatestHealthUseCase(get()) }
    factory { GetHealthHistoryUseCase(get()) }

    // Notification use cases
    factory { GetNotificationsUseCase(get()) }
    factory { MarkNotificationReadUseCase(get()) }
    factory { RegisterFcmTokenUseCase(get()) }

    // Threshold use cases
    factory { GetPetThresholdsUseCase(get()) }
    factory { CreateThresholdUseCase(get()) }
    factory { DeleteThresholdUseCase(get()) }
}
