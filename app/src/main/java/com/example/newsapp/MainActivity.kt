package com.example.newsapp

import android.app.ActionBar
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavGraph
import com.example.newsapp.Presentation.navigation.Routess
import com.example.newsapp.Presentation.navigation.navv
import com.example.newsapp.Presentation.theme.NewsAppTheme
import com.example.newsapp.Presentation.ui.newsVM
import com.example.newsapp.Presentation.ui.onboardingscreen.onboardvm
import com.example.newsapp.Presentation.ui.onboardingscreen.onbodscreen
import com.example.newsapp.domain.Usecase.Readentycase
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    val viewmodel by viewModels<newsVM>()
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        installSplashScreen().apply {
            setKeepOnScreenCondition {
                viewmodel.splashcondition
            }
        }

        setContent {
            NewsAppTheme(dynamicColor = false) {
                val isSystemindarkmode= isSystemInDarkTheme()
                var controller= rememberSystemUiController()
                SideEffect {
                    controller.setSystemBarsColor(
                        color = Color.Transparent,
                        darkIcons=!isSystemindarkmode
                    )
                }
                Box(modifier = Modifier.background(color = MaterialTheme.colorScheme.background)){
val startdestination=viewmodel.startdestination.value
                    navv(startdestination= startdestination)
                }

            }
        }
    }
}

