package com.example.geradortorneioklwc.viewmodel

import androidx.lifecycle.ViewModel
import com.example.geradortorneioklwc.model.Match
import com.example.geradortorneioklwc.model.Team
import com.example.geradortorneioklwc.model.Tournament
import com.example.geradortorneioklwc.repository.TournamentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TournamentViewModel : ViewModel() {
    private val tournamentEngine = Tournament()
    private val repository = TournamentRepository()

    private val _tournamentState = MutableStateFlow(tournamentEngine)

    val tournamentState: StateFlow<Tournament> = _tournamentState

    init {
        val confrontosDarodada1 = repository.getConfrontosInciais()
        tournamentEngine.startTournament(confrontosDarodada1)

        _tournamentState.value = tournamentEngine
    }

    fun marcarVencedor(match: Match, teamOEscolhido: Team) {
        match.winnerTeam = teamOEscolhido
        _tournamentState.value = tournamentEngine
    }

    fun avancarParaRodada2() {
        tournamentEngine.generateRound2()
        _tournamentState.value = tournamentEngine
    }

    fun avancarParaLastChance() {
        tournamentEngine.generateLastChance()
        _tournamentState.value = tournamentEngine
    }

    fun avancarParaQuartas() {
        tournamentEngine.generateQuarterFinals()
        _tournamentState.value = tournamentEngine
    }

    fun avancarParaSemiFinais() {
        tournamentEngine.generateSemiFinals()
        _tournamentState.value = tournamentEngine
    }

    fun avancarParaFinal() {
        tournamentEngine.generateFinals()
        _tournamentState.value = tournamentEngine
    }

    fun finalizarTorneio() {
        tournamentEngine.defineChampion()
        _tournamentState.value = tournamentEngine
    }
}

