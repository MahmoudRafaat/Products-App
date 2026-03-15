package com.example.products_app.di

import androidx.room.Room
import com.example.di_starterapplication.data.repository.ProductsRepository
import com.example.di_starterapplication.data.repository.ProductsRepositoryImpl
import com.example.products_app.data.local.LocalDataSource
import com.example.products_app.data.local.ProductsDataBase
import com.example.products_app.data.local.ProductsLocalDataSource
import com.example.products_app.data.remote.ProductService
import com.example.products_app.data.remote.ProductsRemoteDataSourceImpl
import com.example.products_app.data.remote.RemoteDataSource
import retrofit2.converter.gson.GsonConverterFactory

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit

private const val BASE_URL = "https://dummyjson.com/"

val appModule = module {
    single<ProductsDataBase> {
        Room.databaseBuilder(
            androidContext(),
            ProductsDataBase::class.java,
            "roomdb")
            .build() }

    single { get<ProductsDataBase>().getProductsDao() }

    single<Retrofit> {  Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build() }

    single { get<Retrofit>().create(ProductService::class.java) }


    factory <RemoteDataSource> { ProductsRemoteDataSourceImpl(get()) }
    factory<LocalDataSource> { ProductsLocalDataSource(get()) }

    single<ProductsRepository> { ProductsRepositoryImpl(get(), get()) }
}
