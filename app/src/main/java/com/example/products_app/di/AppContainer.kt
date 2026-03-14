package com.example.products_app.di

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

class AppContainer(application: Application) {
    private val retrofitInstance : Retrofit by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }
    private val productsService: ProductService by lazy {
        retrofitInstance.create(ProductService::class.java)
    }
    private val productsRemoteDataSource: RemoteDataSource by lazy {
        ProductsRemoteDataSourceImpl(productsService)
    }
    private val productsDao: ProductsDao by lazy {
        ProductsDataBase.getInstance(application).getProductsDao()
    }
    private val productsLocalDataSource: LocalDataSource by lazy {
        ProductsLocalDataSource(productsDao)
    }
    val productsRepository: ProductsRepository by lazy {
        ProductsRepositoryImpl(productsRemoteDataSource, productsLocalDataSource)
    }








}