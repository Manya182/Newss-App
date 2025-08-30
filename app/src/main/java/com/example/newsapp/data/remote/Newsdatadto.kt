package com.example.newsapp.data.remote

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName


@Entity(tableName = "NewsTable")
data class Newsdatadto(

    var author: String,
    @PrimaryKey(autoGenerate = false)
    var title:String,
    var description:String,
    var url: String,
    @SerializedName("urlToImage")
    var img: String,
    var publishedAt: String,
    var content: String
 )
