package com.example.geradortorneioklwc.repository

import com.example.geradortorneioklwc.R
import com.example.geradortorneioklwc.model.Team

class TournamentRepository {

    fun getConfrontosInciais(): List<Pair<Team, Team>> {
        val t1 = Team(id = 1, name = "ALPAK FC", logoResId = R.drawable.alpakas )
        val t2 = Team(id = 2, name = "NO RULES FC", logoResId = R.drawable.norules )
        val t3 = Team(id = 3, name = "KARASU", logoResId = R.drawable.karasu )
        val t4 = Team(id = 4, name = "G3X FC", logoResId = R.drawable.g3x )
        val t5 = Team(id = 5, name = "LOS TRONCOS FC", logoResId = R.drawable.lostroncos )
        val t6 = Team(id = 6, name = "DR7", logoResId = R.drawable.dr7 )
        val t7 = Team(id = 7, name = "UNDERDOGS FC", logoResId = R.drawable.underdogs )
        val t8 = Team(id = 8, name = "LA CAPITAL FC", logoResId = R.drawable.lacapital )
        val t9 = Team(id = 9, name = "STALLIONS", logoResId = R.drawable.stallions )
        val t10 = Team(id = 10, name = "DESIMPAIN", logoResId = R.drawable.desimpain )
        val t11 = Team(id = 11, name = "ULTIMATE MÓSTOLES", logoResId = R.drawable.mostoles )
        val t12 = Team(id = 12, name = "ANIQUILADORES FC", logoResId = R.drawable.aniquiladores )
        val t13 = Team(id = 13, name = "PORCINOS FC", logoResId = R.drawable.porcinos )
        val t14 = Team(id = 14, name = "FÚRIA FC", logoResId = R.drawable.furia )
        val t15 = Team(id = 15, name = "ATLÉTICO PARCEROS FC", logoResId = R.drawable.parceros )
        val t16 = Team(id = 16, name = "FWZ", logoResId = R.drawable.fwz )

        return listOf(
            Pair(t1, t2),
            Pair(t3, t4),
            Pair(t5, t6),
            Pair(t7, t8),
            Pair(t9, t10),
            Pair(t11, t12),
            Pair(t13, t14),
            Pair(t15, t16)
        )
    }
}