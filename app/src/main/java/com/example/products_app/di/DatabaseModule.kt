package com.example.products_app.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.products_app.data.local.ProductsDao
import com.example.products_app.data.local.ProductsDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(application: Application): ProductsDataBase {
        return Room.databaseBuilder(
            application,
            ProductsDataBase::class.java,
            "roomdb").build()
    }

    @Provides
    @Singleton
    fun provideProductsDao(database: ProductsDataBase): ProductsDao {
        return database.getProductsDao()
    }
}
