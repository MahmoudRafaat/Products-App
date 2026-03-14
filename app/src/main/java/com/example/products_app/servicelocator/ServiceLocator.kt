package com.example.products_app.servicelocator

import android.app.Application
import com.example.di_starterapplication.data.repository.ProductsRepository
import com.example.di_starterapplication.data.repository.ProductsRepositoryImpl
import com.example.products_app.data.local.LocalDataSource
import com.example.products_app.data.local.ProductsDao
import com.example.products_app.data.local.ProductsDataBase
import com.example.products_app.data.local.ProductsLocalDataSource
import com.example.products_app.data.remote.ProductService
import com.example.products_app.data.remote.ProductsRemoteDataSourceImpl
import com.example.products_app.data.remote.RemoteDataSource
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
private const val BASE_URL = "https://dummyjson.com/"


class ServiceLocator(val application: Application) {
    private val retrofitInstance = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    fun provideProductsDao(): ProductsDao {
        return ProductsDataBase.getInstance(application).getProductsDao()
    }
    fun provideProductsService(): ProductService {
        return retrofitInstance.create(ProductService::class.java)
    }
    fun provideProductsLocalDataSource(): LocalDataSource {
        return ProductsLocalDataSource(this)
    }
    fun provideProductsRemoteDataSource(): RemoteDataSource {
        return ProductsRemoteDataSourceImpl(this)
    }
    fun provideProductsRepository(): ProductsRepository {
        return ProductsRepositoryImpl(
   this
        )
    }



}