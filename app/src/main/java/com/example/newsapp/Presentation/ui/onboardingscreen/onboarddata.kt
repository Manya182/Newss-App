package com.example.newsapp.Presentation.ui.onboardingscreen

import com.example.newsapp.R
import androidx.annotation.DrawableRes

sealed class onboarddata(@DrawableRes var img: Int,var title: String,var desc: String) {
    object firstscreen: onboarddata(R.drawable.onboarding1,"Lorem Ipsum is simply dummy","Lorem Ipsum is simply the dummy text of \n the printing and typesetting industry")
    object secondscreen: onboarddata(R.drawable.onboarding2,"Lorem Ipsum is simply dummy","Lorem Ipsum is simply the dummy text of\n the printing and typesetting industry")
    object thirdscreen: onboarddata(R.drawable.onboarding3,"Lorem Ipsum is simply dummy","Lorem Ipsum is simply the dummy text of \n the printing and typesetting industry")
}