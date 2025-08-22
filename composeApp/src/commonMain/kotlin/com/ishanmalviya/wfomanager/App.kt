package com.ishanmalviya.wfomanager

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import com.ishanmalviya.wfomanager.ui.screens.welcome.WelcomeScreen
import com.ishanmalviya.wfomanager.di.appModule
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication

@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(appModule)
    }) {
        MaterialTheme {
            Navigator(WelcomeScreen()) { navigator ->
                SlideTransition(navigator)
            }
        }
    }
}