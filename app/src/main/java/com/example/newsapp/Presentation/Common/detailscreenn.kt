package com.example.newsapp.Presentation.Common

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.sharp.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.PagingSource
import androidx.paging.compose.LazyPagingItems
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.newsapp.R
import com.example.newsapp.data.remote.Newsdatadto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(sharedvm: Sharedvm){
    Log.d("Mann","Detailscreen")
   val dt= sharedvm.getdata().collectAsState(initial = null)

    val article=sharedvm.shareddata.collectAsState()
    Log.d("Articlesize", article?.value?.title.toString())
    if (article==null){

        EmptyScreen()
    }
    article.value?.let{
    val context= LocalContext.current
    Scaffold (topBar = {
        TopAppBar(
            navigationIcon = {
                Icon(painter = painterResource(R.drawable.ic_back_arrow), contentDescription = "s", modifier = Modifier.clickable{})
            },
            title = {null},
            actions = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(painter = painterResource(R.drawable.ic_bookmark), contentDescription = null, modifier = Modifier.clickable{
                        sharedvm.storedata(it)})
                    Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.clickable{
                        val inten= Intent().apply {
                            action= Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT,"${it.title}\n ${it.url}")
                            type="text/plain"
                        }
                        context.startActivity(inten)
                    })
                    Icon(Icons.Sharp.Menu, contentDescription = null, modifier = Modifier.clickable{
                        val browserintent= Intent(Intent.ACTION_VIEW, Uri.parse(it.url))
                        context.startActivity(browserintent)
                    })
                }
            },


        )
    }){
        innerPadding->
        Column(Modifier.fillMaxSize().padding(innerPadding)) {
            AsyncImage(model = ImageRequest.Builder(context).data(it.img)
                .build(), contentDescription = "s", modifier = Modifier.fillMaxWidth().height(150.dp).padding(8.dp).clip(MaterialTheme.shapes.medium), contentScale = ContentScale.Crop)

            Spacer(modifier = Modifier.height(16.dp))

            Text(it.title, fontSize = 30.sp, color = colorResource(R.color.text_title), fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Text(it.content,color = colorResource(R.color.text_title), fontSize = 13.sp)

            Text(dt.value?.size.toString())


        }

    }
}}