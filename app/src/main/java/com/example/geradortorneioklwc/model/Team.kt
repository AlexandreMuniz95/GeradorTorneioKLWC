package com.example.geradortorneioklwc.model

data class Team(
    val id: Int,
    val name: String,
    val logoResId: Int,
    var victory: Int = 0,
    var defeat: Int = 0,
    var status: StatusTorneio = StatusTorneio.PLAYING,
    val historicalOponentes: MutableList<Int> = mutableListOf()
)

enum class StatusTorneio {
    PLAYING,
    CLASSIFIED_QUARTER,
    CLASSIFIED_SEMI,
    CLASSIFIED_FINAL,
    CHAMPION,
    ELIMINATED
}