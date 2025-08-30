package com.example.newsapp.Presentation.Home

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.newsapp.Presentation.Common.ArticleCardShimmerEffect

import com.example.newsapp.Presentation.Common.EmptyScreen
import com.example.newsapp.Presentation.Common.Sharedvm
import com.example.newsapp.Presentation.Common.searchbaar
import com.example.newsapp.Presentation.navigation.Routess
import com.example.newsapp.data.remote.Newsdatadto


@Composable
fun HomeScreen(navController: NavController,sharedvm: Sharedvm){
    val vm: Homevm= hiltViewModel()
    val lst=vm.nnews.collectAsLazyPagingItems()
    Scaffold(topBar = {HomeTopBar()}, bottomBar = {
        homebotombar(navController)



    }) {
        innerPadding->

        Column (Modifier.fillMaxSize().padding(innerPadding)){

            searchbaar(navController)
            Spacer(modifier = Modifier.height(8.dp))
            ArticleList(lst,navController,sharedvm)

        }

    }

}

@Composable
fun handlePagingResult(articles: LazyPagingItems<Newsdatadto>): Boolean{
    val loadstate=articles.loadState
    val error=when{
        loadstate.refresh is LoadState.Error->loadstate.refresh as LoadState.Error
        loadstate.append is LoadState.Error->loadstate.append as LoadState.Error
        loadstate.prepend is LoadState.Error->loadstate.prepend as LoadState.Error
        else -> null
    }
    return when{
        loadstate.refresh is LoadState.Loading->
        {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                repeat(10) {
                    ArticleCardShimmerEffect(Modifier.padding(16.dp))
                }
            }
            false
        }
        error!=null-> {
            EmptyScreen()
            false
        }

        else -> {true}
    }


}


@Composable
fun ArticleList(articles: LazyPagingItems<Newsdatadto>,navcontroler: NavController,sharedvm: Sharedvm){

    if (articles.itemCount==0){
        EmptyScreen()
    }
    val context= LocalContext.current
    val handlePagingResult=handlePagingResult(articles)
    if (handlePagingResult){
        LazyColumn (modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(vertical = 4.dp)){
            items(count = articles.itemCount,
                key = {index->
                    articles[index]?.title ?: index
                }) {
                    index->
                articles[index]?.let {
                    ArticleCard(it, onClick = {
                        sharedvm.setdaata(it)
                        navcontroler.navigate(Routess.detailsscreen)


                    })
                }

            }

        }
    }

}