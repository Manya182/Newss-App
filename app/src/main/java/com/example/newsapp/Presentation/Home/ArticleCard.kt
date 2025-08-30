package com.example.newsapp.Presentation.Home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.newsapp.Presentation.Common.Sharedvm
import com.example.newsapp.Presentation.navigation.Routess
import com.example.newsapp.data.remote.Newsdatadto
import com.example.newsapp.R

@Composable
fun ArticleCard(article: Newsdatadto,onClick:()-> Unit){
    val context= LocalContext.current
    Row(modifier = Modifier.fillMaxWidth().padding(3.dp).clickable{onClick()}, ) {
        AsyncImage(model = ImageRequest.Builder(context).data(article.img)
            .build(), contentDescription = "s", modifier = Modifier.size(96.dp).clip(MaterialTheme.shapes.medium), contentScale = ContentScale.Crop)
        Column (modifier = Modifier.fillMaxSize(),verticalArrangement = Arrangement.SpaceAround){
            Text(text = article.title, maxLines = 2, color = colorResource(R.color.text_title), overflow = TextOverflow.Ellipsis
            , style = MaterialTheme.typography.bodyMedium,)
            Row (verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()){
                Text(text = article.author?:"Unknown", color = colorResource(R.color.body)
                    , style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                Spacer(Modifier.width(3.dp))
                Text(text = article.publishedAt, color = colorResource(R.color.body)
                    , style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold) )
            }


        }
    }


}