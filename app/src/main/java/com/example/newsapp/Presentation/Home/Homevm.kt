package com.example.newsapp.Presentation.Home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import com.example.newsapp.data.remote.Newsdatadto
import com.example.newsapp.domain.Usecase.dataUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import androidx.paging.cachedIn
@HiltViewModel
class Homevm @Inject constructor
    (private val datcase: dataUsecase): ViewModel() {

        var nnews=  datcase(listOf("bbc-news")).cachedIn(viewModelScope)

    fun onsearchclicked(query: String){
        nnews=datcase(listOf(query)).cachedIn(viewModelScope)

    }



}