package com.example.newsapp.domain.Usecase

import com.example.newsapp.domain.manager.LocaluserManager
import javax.inject.Inject

class SaveEntrycase @Inject constructor
    (private val repo: LocaluserManager) {
    suspend operator fun invoke(){
        repo.saveAppEntry()

    }

}