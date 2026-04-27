package com.example.ravenchallenge.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.ravenchallenge.architecture.nav.HackerNewsNavGraph
import com.example.ravenchallenge.architecture.presentation.list.view.NewListScreen
import com.example.ravenchallenge.ui.theme.RavenChallengeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RavenChallengeTheme {
                HackerNewsNavGraph()
            }
        }
    }
}