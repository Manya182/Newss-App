package com.example.newsapp.Presentation.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.Presentation.navigation.Routess
import com.example.newsapp.data.remote.Newsdto
import com.example.newsapp.domain.Usecase.Readentycase
import com.example.newsapp.domain.Usecase.dataUsecase
import com.example.newsapp.domain.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class newsVM @Inject constructor
    (private val newscase: dataUsecase,readcase: Readentycase): ViewModel(){
    private var _state= MutableStateFlow<Result<Newsdto>>(Result.Idle)
    var state=_state.asStateFlow()
    var splashcondition  by mutableStateOf(true)
        private set


    var startdestination = mutableStateOf<Routess>(Routess.Onboardingscr)
        private set
    fun getdata(topic: String){
        _state.value= Result.Loading





    }

    init {
             viewModelScope.launch {

            readcase().collect{
                    shouldstartfromhomescreen->
                startdestination.value = if (shouldstartfromhomescreen)
                {  Routess.HomeScreen }
                else{
                    Routess.Onboardingscr
                }
                delay(300)
                splashcondition=false
            }
             }

        }

    }
