package com.example.newsapp.Presentation.ui.onboardingscreen


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.R
import kotlinx.coroutines.launch

//@Preview(showSystemUi = true)
@Composable
fun onbodscreen(
    event:(onboardingEvent)-> Unit
){
    var state= rememberPagerState(initialPage = 0, pageCount = {3})
    var scope= rememberCoroutineScope()
    var lst=listOf<onboarddata>(onboarddata.firstscreen, onboarddata.secondscreen,onboarddata.thirdscreen)

    var buttonstate = remember{
        derivedStateOf {
            when(state.currentPage){
                0->listOf("","Next")
                1->listOf("Back","Next")
                2->listOf("Back","Get Started")
                else->listOf("","")
            }

        }

    }
    Column(modifier = Modifier.fillMaxSize())
    {
        HorizontalPager(state) { index ->
            Column(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.9f), verticalArrangement = Arrangement.Top) {
                var el = lst[index]
                Image(
                    painter = painterResource(el.img), contentDescription = "d", modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.7f), contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    el.title,
                    color = colorResource(R.color.display_small),
                    style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(start = 8.dp)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    el.desc,
                    color = colorResource(R.color.text_medium),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 8.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))


//                Spacer(modifier = Modifier.width(146.dp))
//                Row(horizontalArrangement = Arrangement.SpaceAround) {
//                    if (state.currentPage>=0){
//                        Text(text = "Back", modifier = Modifier.align( Alignment.CenterVertically ).padding(4.dp).clickable{
//
//                            if(state.currentPage<=2){
//                                scope.launch{
//                                    state.animateScrollToPage(state.currentPage - 1)
//                                }
//                            }
//
//
//
//                        },colorResource(R.color.text_title))}
//
//                    Button(onClick = {
//                        if(state.currentPage<2){
//                            scope.launch {
//
//                                state.animateScrollToPage(state.currentPage+1)
//
//                            }}
//
//
//                    }, colors = ButtonColors(contentColor = Color.White, containerColor = MaterialTheme.colorScheme.primary, disabledContainerColor = MaterialTheme.colorScheme.primary, disabledContentColor = Color.White), shape = RectangleShape)
//                    {
//                        Text(
//                            text = if(state.currentPage==2) "Get Started" else{
//                                "Next"
//                            },
//                            color = Color.White, modifier = Modifier.padding(start = 8.dp)
//
//                        )
//                    }
//                }


            }

        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {

            pageIndicator(state.currentPage)
            Row {
               if (buttonstate.value[0].isNotEmpty()){
                    Text(text = "Back", modifier = Modifier.align( Alignment.CenterVertically ).padding(4.dp).clickable{

                           if(state.currentPage<=2){
                               scope.launch{
                                    state.animateScrollToPage(state.currentPage - 1)}
                           } },colorResource(R.color.text_title))}
                Button(onClick = {
                    if(state.currentPage<2){
                        scope.launch {

                            state.animateScrollToPage(state.currentPage+1)

                        }}
                    else if (state.currentPage==2){
                        event(onboardingEvent.SaveEntry)
                        //Navigate to home screen
                    }



                }, colors = ButtonColors(contentColor = Color.White, containerColor = MaterialTheme.colorScheme.primary, disabledContainerColor = MaterialTheme.colorScheme.primary, disabledContentColor = Color.White), shape = RoundedCornerShape(4.dp))
                {
                    Text(
                        text = buttonstate.value[1]
                        ,
                        color = Color.White, modifier = Modifier.padding(start = 8.dp)

                    )
                }
                }
                }

        }

    }


