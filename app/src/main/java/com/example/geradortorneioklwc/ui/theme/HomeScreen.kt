package com.example.geradortorneioklwc.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geradortorneioklwc.viewmodel.TournamentViewModel

@Composable
fun HomeScreen(viewModel: TournamentViewModel) {
    val state by viewModel.uiState.collectAsState()
    val estadoDaRolagemLateral = rememberScrollState()
    val estadoDaRolagemVertical = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
                Text(
                    text = "World Clubs Simulator",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black
                )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .horizontalScroll(estadoDaRolagemLateral)
                .verticalScroll(estadoDaRolagemVertical)
                .padding(horizontal = 16.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("ROUND 1", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(16.dp))

                state.matchesRound1.forEach { jogo ->
                    CardPartida(
                        match = jogo,
                        onTimeClicado = { timeSelecionado ->
                            viewModel.marcarVencedor(jogo, timeSelecionado)
                        }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { viewModel.avancarParaRodada2() }) {
                    Text("Gerar Rodada 2")
                }
            }

            Spacer(modifier = Modifier.width(32.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "R2 WINNERS",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                state.matchesRound2Winners.forEach { jogo ->
                    CardPartida(
                        match = jogo,
                        onTimeClicado = { viewModel.marcarVencedor(jogo, it) })
                }
            }

            Spacer(modifier = Modifier.width(32.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "R2 LOSERS",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                state.matchesRound2Losers.forEach { jogo ->
                    CardPartida(
                        match = jogo,
                        onTimeClicado = { viewModel.marcarVencedor(jogo, it) })
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { viewModel.avancarParaLastChance() }) {
                    Text("Gerar Last Chance")
                }
            }

            Spacer(modifier = Modifier.width(32.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "LAST CHANCE",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                state.matchesLastChance.forEach { jogo ->
                    CardPartida(
                        match = jogo,
                        onTimeClicado = { viewModel.marcarVencedor(jogo, it) })
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { viewModel.avancarParaQuartas() }) {
                    Text("Gerar Quarter Finals")
                }
            }

            Spacer(modifier = Modifier.width(32.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "QUARTER FINALS",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                state.matchesQuarterFinals.forEach { jogo ->
                    CardPartida(
                        match = jogo,
                        onTimeClicado = { viewModel.marcarVencedor(jogo, it) })
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { viewModel.avancarParaSemiFinais() }) {
                    Text("Gerar Semi Finals")
                }
            }

            Spacer(modifier = Modifier.width(32.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "SEMI FINALS",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                state.matchesSemiFinals.forEach { jogo ->
                    CardPartida(
                        match = jogo,
                        onTimeClicado = { viewModel.marcarVencedor(jogo, it) })
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { viewModel.avancarParaFinal() }) {
                    Text("Gerar Finals")
                }
            }

            Spacer(modifier = Modifier.width(32.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "FINALS",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

                state.matchesFinals.forEach { jogo ->
                    CardPartida(
                        match = jogo,
                        onTimeClicado = { viewModel.marcarVencedor(jogo, it) })
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { viewModel.finalizarTorneio() }) {
                    Text("Definir Campeão")
                }
            }
        }
    }
}