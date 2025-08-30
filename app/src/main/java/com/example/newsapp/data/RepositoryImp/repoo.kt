package com.example.newsapp.data.RepositoryImp

import com.example.newsapp.data.remote.NewsApiService
import com.example.newsapp.data.remote.Newsdatadto
import com.example.newsapp.data.remote.Newsdto
import com.example.newsapp.domain.RepoInterface.repointerface
import com.example.newsapp.domain.util.Result
import javax.inject.Inject

class repoo @Inject constructor
    (private val api: NewsApiService): repointerface
{
    override suspend fun getdata(topic: String): Result<Newsdto>{
       return try {
           Result.Success(api.getdatabykey(topic))



        }
        catch (e: Exception){
            Result.Error(e.localizedMessage?:"Unknown error occured")

        }
    }




}