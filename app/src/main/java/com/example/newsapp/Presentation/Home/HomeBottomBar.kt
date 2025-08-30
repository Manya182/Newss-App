package com.example.newsapp.Presentation.Home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.newsapp.Presentation.navigation.Routess
import com.example.newsapp.R

@Composable
fun homebotombar(navController: NavController){
    BottomAppBar {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.Top) {

            Box(Modifier.clickable{navController.navigate(Routess.HomeScreen)}){
                imgbottom(R.drawable.ic_home,"Home")
            }
            Box(Modifier.clickable{navController.navigate(Routess.SearchScreen)}){
                imgbottom(R.drawable.ic_search,"Search")

            }
            Box(Modifier.clickable{navController.navigate(Routess.BookMarkScreen)}){
                imgbottom(R.drawable.ic_bookmark,"Bookmark")

            }



        }
    }
}

@Composable
fun imgbottom(@DrawableRes img:Int,title: String){
    Column(Modifier.fillMaxHeight(), verticalArrangement = Arrangement.Center) {
        Image(painter = painterResource(img), contentDescription = null)
        Text(title, color = colorResource(R.color.text_title), fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
    }


}
