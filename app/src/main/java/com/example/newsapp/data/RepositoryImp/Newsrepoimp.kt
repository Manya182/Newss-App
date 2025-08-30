package com.example.newsapp.data.RepositoryImp

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.newsapp.data.remote.NewsApiService
import com.example.newsapp.data.remote.NewsPgingsource
import com.example.newsapp.data.remote.Newsdatadto
import com.example.newsapp.data.remote.Newsdto
import com.example.newsapp.data.remote.nnewsdto
import com.example.newsapp.domain.RepoInterface.Newsrepointerface
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class Newsrepoimp @Inject constructor
    (private val api: NewsApiService
    ): Newsrepointerface{


    override fun getNews(sources: List<String>): Flow<PagingData<Newsdatadto>> {
        return Pager(
            pagingSourceFactory = { NewsPgingsource(api, sources.joinToString(separator = ",")) },
            config = PagingConfig(pageSize = 10)

        ).flow
    }

}