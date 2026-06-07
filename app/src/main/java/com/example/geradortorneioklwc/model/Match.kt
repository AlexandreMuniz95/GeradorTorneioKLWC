package com.example.geradortorneioklwc.model

data class Match(
    val idMatch: Int,
    val teamA: Team,
    val teamB: Team,
    var winnerTeam: Team? = null
) {
    fun getLoser(): Team? {
        if (winnerTeam == null) return null
        return if (winnerTeam == teamA) teamB else teamA
    }
}