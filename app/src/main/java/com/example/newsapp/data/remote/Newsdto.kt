package com.example.newsapp.data.remote

import com.google.gson.annotations.SerializedName

data class Newsdto(
    @SerializedName("articles")
    var newsdata:List<Newsdatadto>
)
