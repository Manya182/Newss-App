package com.example.newsapp.domain.manager

import kotlinx.coroutines.flow.Flow

interface LocaluserManager {
    suspend fun  saveAppEntry()
    fun readAppEntry(): Flow<Boolean>
}