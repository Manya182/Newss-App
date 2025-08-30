package com.example.newsapp.Presentation.ui.onboardingscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.domain.Usecase.Readentycase
import com.example.newsapp.domain.Usecase.SaveEntrycase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class onboardvm @Inject constructor
    (private val readcase: Readentycase,private val savecase: SaveEntrycase): ViewModel() {

    fun onEvent(event: onboardingEvent){
        when(event){
            onboardingEvent.SaveEntry -> {
                viewModelScope.launch {
                    savecase()
                }
            }
        }

    }


}