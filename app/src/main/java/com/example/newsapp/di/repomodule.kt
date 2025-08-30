package com.example.newsapp.di

import com.example.newsapp.data.RepositoryImp.Newsrepoimp
import com.example.newsapp.data.RepositoryImp.repoo
import com.example.newsapp.domain.RepoInterface.Newsrepointerface
import com.example.newsapp.domain.RepoInterface.repointerface
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class repomodule {
    @Binds
    @Singleton
    abstract fun repointerfimp(imp: Newsrepoimp): Newsrepointerface

}