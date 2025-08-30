package com.example.newsapp.di

import android.content.Context
import androidx.room.Room
import com.example.newsapp.data.local.database.Newsdb
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object dbmodule {
    @Provides
     fun getdbob(@ApplicationContext context: Context): Newsdb{
         return Room.databaseBuilder(context, Newsdb::class.java,"Newsdatabase")
             .build()
     }

}