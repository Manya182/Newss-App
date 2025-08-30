package com.example.newsapp.di

import com.example.newsapp.data.manager.localManagerImp
import com.example.newsapp.domain.manager.LocaluserManager
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class localmanagermodule {

    @Binds
    @Singleton
    abstract fun bindlocal(impl: localManagerImp): LocaluserManager
}