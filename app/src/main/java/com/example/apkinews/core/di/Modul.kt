package com.example.apkinews.core.di

import com.example.apkinews.core.data.repositoryImp.repositoryImp
import com.example.apkinews.core.domain.api.apiInstance
import com.example.apkinews.core.domain.repository.repository
import com.example.apkinews.core.domain.useCase.getLetestNewUseCase
import com.example.apkinews.core.utils.apiComponents
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object Modul {

    @Singleton
    @Provides
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder().baseUrl(apiComponents.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Singleton
    @Provides
    fun provideInstance(retrofit: Retrofit): apiInstance{
        return retrofit.create(apiInstance::class.java)
    }

    @Singleton
    @Provides
    fun provideRepository(apiInstance: apiInstance): repository {
        return repositoryImp(apiInstance)
    }
//    @Singleton
//    @Provides
//    fun provideuseCae(repository: repository): getLetestNewUseCase {
//        return getLetestNewUseCase(repository)
//    }

}