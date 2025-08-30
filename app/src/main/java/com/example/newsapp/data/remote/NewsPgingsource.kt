package com.example.newsapp.data.remote

import androidx.compose.runtime.remember
import androidx.paging.PagingSource
import androidx.paging.PagingState

class NewsPgingsource(private val newsApi: NewsApiService,
    private val sources: String): PagingSource<Int, Newsdatadto>() {
    override fun getRefreshKey(state: PagingState<Int, Newsdatadto>): Int? {
        return state.anchorPosition?.let {

            state.closestPageToPosition(it)?.prevKey?.plus(1)?:state.closestPageToPosition(it)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Newsdatadto> {
        val page=params.key?:1
        return try {
            val newsResponse=newsApi.getyoutubedata(page,sources)

            val newsres=newsResponse.newsdata.distinctBy { it.title }
            val nxtpage=newsres.isEmpty()

            LoadResult.Page(
                data = newsres,
                prevKey = if(page==1) null else page-1,
                nextKey=if(nxtpage) null else page+1

            )




        }
        catch (e: Exception){

            LoadResult.Error(e)
        }
    }


}