package com.example.geradortorneioklwc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.geradortorneioklwc.ui.theme.HomeScreen
import com.example.geradortorneioklwc.viewmodel.TournamentViewModel

class MainActivity : ComponentActivity() {
    private val tournamentViewModel: TournamentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HomeScreen(viewModel = tournamentViewModel)
        }
    }
}