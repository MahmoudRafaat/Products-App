package com.example.products_app

import android.app.Application
import com.example.products_app.di.appModule
import com.example.products_app.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class ProductsApplication: Application() {


    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ProductsApplication)
            modules(appModule, viewModelModule)
        }
    }
}