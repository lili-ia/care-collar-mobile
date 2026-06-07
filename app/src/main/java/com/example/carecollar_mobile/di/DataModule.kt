package com.example.carecollar_mobile.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.carecollar_mobile.data.local.TokenDataStore
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "carecollar_prefs")

val dataModule = module {
    single<DataStore<Preferences>> { androidContext().dataStore }
    single { TokenDataStore(get()) }
}
