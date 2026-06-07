package com.example.carecollar_mobile.di

import com.example.carecollar_mobile.presentation.auth.AuthViewModel
import com.example.carecollar_mobile.presentation.collar.CollarViewModel
import com.example.carecollar_mobile.presentation.health.HealthViewModel
import com.example.carecollar_mobile.presentation.map.MapViewModel
import com.example.carecollar_mobile.presentation.notification.NotificationViewModel
import com.example.carecollar_mobile.presentation.pet.AddEditPetViewModel
import com.example.carecollar_mobile.presentation.pet.PetDetailViewModel
import com.example.carecollar_mobile.presentation.pet.PetListViewModel
import com.example.carecollar_mobile.presentation.splash.SplashViewModel
import com.example.carecollar_mobile.presentation.threshold.ThresholdViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::AuthViewModel)
    viewModelOf(::SplashViewModel)
    viewModelOf(::PetListViewModel)
    viewModelOf(::PetDetailViewModel)
    viewModelOf(::AddEditPetViewModel)
    viewModelOf(::CollarViewModel)
    viewModelOf(::HealthViewModel)
    viewModelOf(::MapViewModel)
    viewModelOf(::NotificationViewModel)
    viewModelOf(::ThresholdViewModel)
}
