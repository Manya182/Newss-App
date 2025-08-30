package com.example.newsapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("v2/everything?apiKey=c8cc33f6929b46689df075b7137411c1")
    suspend fun getdatabykey(@Query("q") topic: String): Newsdto
    @GET("v2/top-headlines?apiKey=c8cc33f6929b46689df075b7137411c1")
    suspend fun getheadlines(@Query("q") tpic: String):Newsdto
    @GET("v2/everything?apiKey=c8cc33f6929b46689df075b7137411c1")
    suspend fun getyoutubedata(@Query("page")page: Int,
                               @Query("sources") source: String): nnewsdto

}
