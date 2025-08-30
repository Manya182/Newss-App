package com.example.newsapp.Presentation.Search

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.newsapp.Presentation.Common.searchbaar

@Composable
fun searchscreen(navController: NavController){
    Column {
        searchbaar(navController)

    }
}