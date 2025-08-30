package com.example.newsapp.domain.Usecase

import com.example.newsapp.domain.manager.LocaluserManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class Readentycase @Inject constructor
    (private val repo: LocaluserManager) {
     operator fun invoke():Flow<Boolean>{
        return repo.readAppEntry()

    }
}