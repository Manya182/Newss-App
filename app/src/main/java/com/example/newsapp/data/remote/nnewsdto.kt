package com.example.newsapp.data.remote

import com.google.gson.annotations.SerializedName

data class nnewsdto(
    @SerializedName("articles")
    var newsdata:List<Newsdatadto>,
    var totalResults: Int
)
