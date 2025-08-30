package com.example.newsapp.Presentation.Search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.newsapp.data.remote.Newsdatadto
import com.example.newsapp.domain.Usecase.dataUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class searchvm @Inject constructor(private val dataUsecase: dataUsecase) : ViewModel(){

    fun onsearchclicke(query: String): Flow<PagingData<Newsdatadto>>{
        return dataUsecase(listOf(query)).cachedIn(viewModelScope)


    }
}