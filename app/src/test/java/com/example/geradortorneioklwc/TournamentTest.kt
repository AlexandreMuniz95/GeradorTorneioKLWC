package com.example.geradortorneioklwc

import com.example.geradortorneioklwc.model.Match
import com.example.geradortorneioklwc.model.StatusTorneio
import com.example.geradortorneioklwc.model.Team
import com.example.geradortorneioklwc.model.Tournament
import org.junit.Test

class TournamentTest {

    @Test
    fun testTournamentSimulation() {
    // 1. Criamos o motor do torneio
    val torneio = Tournament()

    // 2. Criamos os 16 Teams com names e IDs de logo fictícios (usando 0 por enquanto)
    val Team1 = Team(id = 1, name = "Saiyans FC", logoResId = 0)
    val Team2 = Team(id = 2, name = "Porcinos FC", logoResId = 0)
    val Team3 = Team(id = 3, name = "Aniquiladores", logoResId = 0)
    val Team4 = Team(id = 4, name = "Ultimate Móstoles", logoResId = 0)
    val Team5 = Team(id = 5, name = "Kunisports", logoResId = 0)
    val Team6 = Team(id = 6, name = "Jijantes FC", logoResId = 0)
    val Team7 = Team(id = 7, name = "PIO FC", logoResId = 0)
    val Team8 = Team(id = 8, name = "Los Troncos", logoResId = 0)
    val Team9 = Team(id = 9, name = "1K FC", logoResId = 0)
    val Team10 = Team(id = 10, name = "El Barrio", logoResId = 0)
    val Team11 = Team(id = 11, name = "XBUYER TEAM", logoResId = 0)
    val Team12 = Team(id = 12, name = "Rayo de Barcelona", logoResId = 0)
    val Team13 = Team(id = 13, name = "Furia FC", logoResId = 0)
    val Team14 = Team(id = 14, name = "Murash FC", logoResId = 0)
    val Team15 = Team(id = 15, name = "G3X FC", logoResId = 0)
    val Team16 = Team(id = 16, name = "Stallions", logoResId = 0)

    // 3. Montamos a lista com os 8 confrontos PRÉ-ESTABELECIDOS que você possui
    val confrontosIniciais = listOf(
        Pair(Team1, Team2),   // Jogo 1
        Pair(Team3, Team4),   // Jogo 2
        Pair(Team5, Team6),   // Jogo 3
        Pair(Team7, Team8),   // Jogo 4
        Pair(Team9, Team10),  // Jogo 5
        Pair(Team11, Team12), // Jogo 6
        Pair(Team13, Team14), // Jogo 7
        Pair(Team15, Team16)  // Jogo 8
    )

    // 4. LIGAMOS O MOTOR
    torneio.startTournament(confrontosIniciais)

    // 5. SIMULAÇÃO DA RODADA 1 (Forçando cliques manuais nos vencedores)
    // Vamos dizer que todos os Teams da esquerda (teamA) venceram a R1
    torneio.matchesRound1.forEach { jogo ->
        jogo.winnerTeam = jogo.teamA // Simulando o clique na logo do Team A
    }

    // 6. AVANÇANDO DE FASE
    torneio.generateRound2()

    // 7. SIMULAÇÃO DA RODADA 2
    // Na chave dos vencedores, o Team A ganha. Na dos perdedores, o Team B ganha.
    torneio.matchesRound2Winners.forEach { it.winnerTeam = it.teamA }
    torneio.matchesRound2Losers.forEach { it.winnerTeam = it.teamB }

    // 8. GERANDO O LAST CHANCE
    torneio.generateLastChance()
    torneio.matchesLastChance.forEach { it.winnerTeam = it.teamA }

    // 9. QUARTAS DE FINAL (Sorteio por potes)
    torneio.generateQuarterFinals()
    torneio.matchesQuarterFinals.forEach { it.winnerTeam = it.teamA }

    // 10. SEMIFINAIS
    torneio.generateSemiFinals()
    torneio.matchesSemiFinals.forEach { it.winnerTeam = it.teamA }

    // 11. GRANDE FINAL
    torneio.generateFinals()
    torneio.matchesFinals[0].winnerTeam = torneio.matchesFinals[0].teamA

    // 12. COROAÇÃO DO CAMPEÃO
    torneio.defineChampion()
}}