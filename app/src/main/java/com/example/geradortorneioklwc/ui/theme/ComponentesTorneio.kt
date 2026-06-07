package com.example.geradortorneioklwc.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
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