package com.example.newsapp.data.local.Daoo

import android.util.Log
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.newsapp.data.remote.Newsdatadto
import kotlinx.coroutines.flow.Flow

@Dao
interface Newssdao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
     suspend fun savedata(article: Newsdatadto){
        Log.d("RoomDebug", "Attempting to save article: ${article.title}")
     }

    @Query("Select * from NewsTable")
     fun getdata(): Flow<List<Newsdatadto?>>
}