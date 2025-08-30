package com.example.newsapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.newsapp.data.local.Daoo.Newssdao
import com.example.newsapp.data.remote.Newsdatadto

@Database(entities = [Newsdatadto::class], version = 1)
abstract class Newsdb: RoomDatabase() {
    abstract fun getdao(): Newssdao
}