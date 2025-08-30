package com.example.newsapp.domain.RepoInterface

import android.adservices.topics.Topic
import androidx.paging.PagingData
import com.example.newsapp.data.remote.Newsdto
import com.example.newsapp.domain.util.Result
import kotlinx.coroutines.flow.Flow

interface repointerface {
    suspend fun getdata(topic: String): Result<Newsdto>

}