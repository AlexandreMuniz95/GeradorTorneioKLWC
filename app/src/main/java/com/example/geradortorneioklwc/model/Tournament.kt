package com.example.geradortorneioklwc.model

class Tournament {
    val allTeams = mutableListOf<Team>()

    val matchesRound1 = mutableListOf<Match>()
    val matchesRound2Winners = mutableListOf<Match>()
    val matchesRound2Losers = mutableListOf<Match>()
    val matchesLastChance = mutableListOf<Match>()
    val matchesQuarterFinals = mutableListOf<Match>()
    val matchesSemiFinals = mutableListOf<Match>()
    val matchesFinals = mutableListOf<Match>()

    fun startTournament(fixedPairsRound1: List<Pair<Team, Team>>) {

        if (fixedPairsRound1.size != 8) {
            println("Erro: São necessários exatamente 8 confrontos inciais.")
            return
        }

        allTeams.clear()
        matchesRound1.clear()

        var matchId = 1

        for (par in fixedPairsRound1) {
            val timeA = par.first
            val timeB = par.second

            allTeams.add(timeA)
            allTeams.add(timeB)

            val game = Match(
                idMatch = matchId,
                teamA = timeA,
                teamB = timeB
            )
            matchesRound1.add(game)
            matchId++
        }
        println ("Torneio iniciado!")
    }

    fun generateRound2() {

        val allGamesDisputed = matchesRound1.all { it.winnerTeam != null }
        if(!allGamesDisputed) {
            println("Erro: Não é possível gerar a Rodada 2. Ainda há jogos pendentes na Rodada")
            return
        }
        
        matchesRound2Winners.clear()
        matchesRound2Losers.clear()
        
        var nextMatchId = 9
        
        for (i in 0 until 8 step 2) {
            val gameA = matchesRound1[i]
            val gameB = matchesRound1[i + 1]
            
            val winnerGameA = gameA.winnerTeam!!
            val winnerGameB = gameB.winnerTeam!!
            
            val winnersGames = Match(
                idMatch = nextMatchId,
                teamA = winnerGameA,
                teamB = winnerGameB
            )
            matchesRound2Winners.add(winnersGames)
            nextMatchId++
            
            val loserGameA = gameA.getLoser()!!
            val loserGameB = gameB.getLoser()!!
            
            val losersGames = Match(
                idMatch = nextMatchId,
                teamA = loserGameA,
                teamB = loserGameB
            )
            matchesRound2Losers.add(losersGames)
            nextMatchId++
        }
        println("Rodada 2 Gerada!")
    }

    fun generateLastChance() {

        val winnersPronto = matchesRound2Winners.all { it.winnerTeam != null }
        val losersPronto = matchesRound2Losers.all { it.winnerTeam != null }

        if (!winnersPronto || !losersPronto) {
            println("Erro: Não é possível gerar a Last Chance. Ainda há jogos pendentes na Rodada 2")
            return
        }

        matchesLastChance.clear()

        var nextMatchId = 17

        for (i in 0 until 4) {
            val gameWinners = matchesRound2Winners[i]
            val gameLosers = matchesRound2Losers[3 - i]

            val teamDownWinner = gameWinners.getLoser()!!

            val teamUpperLoser = gameLosers.winnerTeam!!

            val lastChance = Match(
                idMatch = nextMatchId,
                teamA = teamDownWinner,
                teamB = teamUpperLoser
            )

            matchesLastChance.add(lastChance)
            nextMatchId++
        }
        println("Rodada Last Chance Gerada!")
    }

    fun generateQuarterFinals() {
        val round2WinnersPronto = matchesRound2Winners.all { it.winnerTeam != null }
        val lastChancePronto = matchesLastChance.all { it.winnerTeam != null }

        if (!round2WinnersPronto || !lastChancePronto) {
            println("Erro: Não é possivel gerar as Quartas de final. Há jogos pendentes nas Rodadas 2 e/ou Last Chance")
            return
        }

        matchesQuarterFinals.clear()

        var nextMatchId = 21

        val potHeads = matchesRound2Winners.map { it.winnerTeam!! }.shuffled()

        val potChallenger = matchesLastChance.map { it.winnerTeam!! }.shuffled()

        for (i in 0 until 4) {
            val winnersHeads = potHeads[i]
            val challengers = potChallenger[i]

            winnersHeads.status = StatusTorneio.CLASSIFIED_QUARTER
            challengers.status = StatusTorneio.CLASSIFIED_QUARTER

            val gameQuarter = Match(
                idMatch = nextMatchId,
                teamA = winnersHeads,
                teamB = challengers
            )

            matchesQuarterFinals.add(gameQuarter)
            nextMatchId++
        }

        println("Quartas de Final sorteadas")
    }

    fun generateSemiFinals() {

        val quarterFinalsPronto = matchesQuarterFinals.all { it.winnerTeam != null }

        if (!quarterFinalsPronto) {
            return
        }

        matchesSemiFinals.clear()

        var nextMatchId = 25

        for (i in 0 until 4 step 2) {
            val gameQuarterA = matchesQuarterFinals[i]
            val gameQuarterB = matchesQuarterFinals[i + 1]

            val winnerA = gameQuarterA.winnerTeam!!
            val winnerB = gameQuarterB.winnerTeam!!

            winnerA.status = StatusTorneio.CLASSIFIED_SEMI
            winnerB.status = StatusTorneio.CLASSIFIED_SEMI

            val semiFinal = Match(
                idMatch = nextMatchId,
                teamA = winnerA,
                teamB = winnerB
            )
            matchesSemiFinals.add(semiFinal)
            nextMatchId++
        }
        println("Semifinais Gerada!")
    }

    fun generateFinals() {

        val semiFinalsPronto = matchesSemiFinals.all { it.winnerTeam != null }

        if (!semiFinalsPronto) {
            return
        }

        matchesFinals.clear()

        var nextMatchId = 27

        val winnerSemi1 = matchesSemiFinals[0].winnerTeam
        val winnerSemi2 = matchesSemiFinals[1].winnerTeam

        winnerSemi1!!.status = StatusTorneio.CLASSIFIED_FINAL
        winnerSemi2!!.status = StatusTorneio.CLASSIFIED_FINAL

        val final = Match(
            idMatch = nextMatchId,
            teamA = winnerSemi1,
            teamB = winnerSemi2
        )
        matchesFinals.add(final)

        println("Final Gerada!")
    }

    fun defineChampion() {
        val finalsPronto = matchesFinals.all { it.winnerTeam != null }

        if (!finalsPronto) {
            println("Erro: A final ainda não foi disputada.")
            return
        }

        val champion = matchesFinals[0].winnerTeam

        champion!!.status = StatusTorneio.CHAMPION

        println("Eis o time Campeão do Mundo de Clubes da Kings League: ${champion.name}!")
    }
}