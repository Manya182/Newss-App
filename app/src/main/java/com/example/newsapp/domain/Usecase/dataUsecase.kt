package com.example.newsapp.domain.Usecase

import androidx.paging.PagingData
import com.example.newsapp.data.remote.Newsdatadto
import com.example.newsapp.data.remote.Newsdto
import com.example.newsapp.domain.RepoInterface.Newsrepointerface
import com.example.newsapp.domain.RepoInterface.repointerface
import com.example.newsapp.domain.util.Result
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class dataUsecase @Inject constructor
    (private val repo: Newsrepointerface) {
     operator fun invoke(topic: List<String>):Flow<PagingData<Newsdatadto>> {
        return repo.getNews(topic)


    }
}