package com.example.geradortorneioklwc.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geradortorneioklwc.model.Match
import com.example.geradortorneioklwc.model.Team

@Composable
//Quadrado da logo do time
fun CardLogoTime(
    team: Team?,
    isWinner: Boolean,
    isLoser: Boolean,
    onClick: () -> Unit
) {
    // Cor da borda com base no estado do jogo
    val corBorda = when {
        isWinner -> Color.Green
        isLoser -> Color.Red.copy(alpha = 0.4f)
        team == null -> Color.LightGray
        else -> Color.Gray
    }
    Box(
        modifier = Modifier
            .size(64.dp)
            .border(width = 2.dp, color = corBorda, shape = RoundedCornerShape(8.dp))
            .clickable(enabled = team != null) { onClick() },
    ) {
        if (team != null && team.logoResId != 0) {
            Image(
                painter = painterResource(id = team.logoResId),
                contentDescription = "Logo do ${team.name}",
                modifier = Modifier.size(48.dp)
            )
        }
    }
}

@Composable
fun CardPartida(
    match: Match,
    onTimeClicado: (Team) -> Unit
) {
    val winner = match.winnerTeam
    val loser = match.getLoser()

    Row(
        modifier = Modifier
            .padding(8.dp)
            .background(
                color = Color(0xFF1E1E1E),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = "JOGO ${String.format("%02d", match.idMatch)}",
            color = Color.LightGray,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            CardLogoTime(
                team = match.teamA,
                isWinner = winner == match.teamA,
                isLoser = loser == match.teamA,
                onClick = { onTimeClicado(match.teamA) }
            )
        }

        Text(
            text = "VS",
            color = Color.Gray,
            fontSize = 10.sp,
            modifier = Modifier.padding(vertical = 4.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            CardLogoTime(
                team = match.teamB,
                isWinner = winner == match.teamB,
                isLoser = loser == match.teamB,
                onClick = { onTimeClicado(match.teamB) }
            )
        }
    }
}