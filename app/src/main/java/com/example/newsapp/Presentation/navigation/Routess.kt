package com.example.newsapp.Presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routess {
    @Serializable
    object HomeScreen: Routess()
    @Serializable
    object Onboardingscr: Routess()
    @Serializable
    object SearchScreen: Routess()
    @Serializable
    object BookMarkScreen: Routess()
    @Serializable
    object detailsscreen: Routess()
}