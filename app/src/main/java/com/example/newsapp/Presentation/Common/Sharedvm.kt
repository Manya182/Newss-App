package com.example.newsapp.Presentation.Common

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.data.local.database.Newsdb
import com.example.newsapp.data.remote.Newsdatadto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class Sharedvm @Inject constructor(private val db: Newsdb)
    : ViewModel() {
    private var _shareddata= MutableStateFlow<Newsdatadto?>(null)
    val shareddata=_shareddata.asStateFlow()
    fun setdaata(article: Newsdatadto?){
       _shareddata.value=article
    }

    fun storedata(article: Newsdatadto){

            viewModelScope.launch {
                db.getdao().savedata(article)}
    }
    fun getdata(): Flow<List<Newsdatadto?>>{
        return db.getdao().getdata()


    }
    init {
        getdata()
    }

}