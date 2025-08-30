package com.example.newsapp.domain.RepoInterface

import androidx.paging.PagingData
import com.example.newsapp.data.remote.Newsdatadto
import com.example.newsapp.data.remote.nnewsdto
import kotlinx.coroutines.flow.Flow

interface Newsrepointerface {
    fun getNews(sources:List<String>): Flow<PagingData<Newsdatadto>>
}