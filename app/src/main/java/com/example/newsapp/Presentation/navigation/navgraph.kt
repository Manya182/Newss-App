package com.example.newsapp.Presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable


import androidx.navigation.compose.rememberNavController
import com.example.newsapp.Presentation.Bookmark.BookMarkScreen
import com.example.newsapp.Presentation.Common.DetailsScreen
import com.example.newsapp.Presentation.Common.Sharedvm
import com.example.newsapp.Presentation.Home.HomeScreen
import com.example.newsapp.Presentation.Search.searchscreen
import com.example.newsapp.Presentation.navigation.Routess.BookMarkScreen
import com.example.newsapp.Presentation.ui.mainscreen
import com.example.newsapp.Presentation.ui.newsVM
import com.example.newsapp.Presentation.ui.onboardingscreen.onboardvm
import com.example.newsapp.Presentation.ui.onboardingscreen.onbodscreen
import okhttp3.Route

@Composable
fun navv(startdestination: Routess){
    var controller=rememberNavController()
    val viewmodel:onboardvm= hiltViewModel()
    val newsvm:newsVM=hiltViewModel()
    val sharedvm: Sharedvm=hiltViewModel()

    NavHost(controller, startDestination = startdestination, builder ={
        composable <Routess.Onboardingscr>{
            onbodscreen(viewmodel::onEvent)
        }
        composable<Routess.HomeScreen> {
            HomeScreen(controller,sharedvm)
        }
        composable <Routess.SearchScreen>{
            searchscreen(controller)

        }
        composable <Routess.detailsscreen>{
//            DetailsScreen()
            DetailsScreen(sharedvm)

        }
        composable<Routess.BookMarkScreen> { BookMarkScreen() }

    } )

}

