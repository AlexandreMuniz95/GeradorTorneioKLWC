package com.example.geradortorneioklwc.viewmodel

import androidx.lifecycle.ViewModel
import com.example.geradortorneioklwc.model.Match
import com.example.geradortorneioklwc.model.Team
import com.example.geradortorneioklwc.model.Tournament
import com.example.geradortorneioklwc.repository.TournamentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class TournamentUiState(
    val matchesRound1: List<Match> = emptyList(),
    val matchesRound2Winners: List<Match> = emptyList(),
    val matchesRound2Losers: List<Match> = emptyList(),
    val matchesLastChance: List<Match> = emptyList(),
    val matchesQuarterFinals: List<Match> = emptyList(),
    val matchesSemiFinals: List<Match> = emptyList(),
    val matchesFinals: List<Match> = emptyList()
)

class TournamentViewModel : ViewModel() {
    private val tournamentEngine = Tournament()
    private val repository = TournamentRepository()

    // O canal agora guarda o nosso UiState imutável, e não a engine direta
    private val _uiState = MutableStateFlow(TournamentUiState())
    val uiState: StateFlow<TournamentUiState> = _uiState

    init {
        val confrontosDarodada1 = repository.getConfrontosInciais()
        tournamentEngine.startTournament(confrontosDarodada1)

        // Dispara o estado inicial
        atualizarEstado()
    }

    /**
     * Função crucial: Ela força a criação de uma nova instância de listas na memória.
     * Isso quebra a otimização do Compose e obriga a recomposição imediata.
     */
    private fun atualizarEstado() {
        _uiState.value = TournamentUiState(
            // O .map { it.copy() } clona cada partida individualmente, gerando novas referências de memória
            matchesRound1 = tournamentEngine.matchesRound1.map { it.copy() },
            matchesRound2Winners = tournamentEngine.matchesRound2Winners.map { it.copy() },
            matchesRound2Losers = tournamentEngine.matchesRound2Losers.map { it.copy() },
            matchesLastChance = tournamentEngine.matchesLastChance.map { it.copy() },
            matchesQuarterFinals = tournamentEngine.matchesQuarterFinals.map { it.copy() },
            matchesSemiFinals = tournamentEngine.matchesSemiFinals.map { it.copy() },
            matchesFinals = tournamentEngine.matchesFinals.map { it.copy() }
        )
    }

    fun marcarVencedor(match: Match, teamOEscolhido: Team) {
        // 1. Encontra em qual rodada essa partida está e substitui o objeto por uma CÓPIA NOVA

        // Procura na Rodada 1
        val indexR1 = tournamentEngine.matchesRound1.indexOfFirst { it.idMatch == match.idMatch }
        if (indexR1 != -1) {
            // Alteramos o objeto na marra dentro da lista do motor
            tournamentEngine.matchesRound1[indexR1].winnerTeam = teamOEscolhido
        }

        // Procura na Rodada 2 Vencedores
        val indexR2W = tournamentEngine.matchesRound2Winners.indexOfFirst { it.idMatch == match.idMatch }
        if (indexR2W != -1) {
            tournamentEngine.matchesRound2Winners[indexR2W].winnerTeam = teamOEscolhido
        }

        // Procura na Rodada 2 Perdedores
        val indexR2L = tournamentEngine.matchesRound2Losers.indexOfFirst { it.idMatch == match.idMatch }
        if (indexR2L != -1) {
            tournamentEngine.matchesRound2Losers[indexR2L].winnerTeam = teamOEscolhido
        }

        // Procura no Last Chance
        val indexLC = tournamentEngine.matchesLastChance.indexOfFirst { it.idMatch == match.idMatch }
        if (indexLC != -1) {
            tournamentEngine.matchesLastChance[indexLC].winnerTeam = teamOEscolhido
        }

        // Procura nas Quartas
        val indexQF = tournamentEngine.matchesQuarterFinals.indexOfFirst { it.idMatch == match.idMatch }
        if (indexQF != -1) {
            tournamentEngine.matchesQuarterFinals[indexQF].winnerTeam = teamOEscolhido
        }

        // Procura na Semi
        val indexSF = tournamentEngine.matchesSemiFinals.indexOfFirst { it.idMatch == match.idMatch }
        if (indexSF != -1) {
            tournamentEngine.matchesSemiFinals[indexSF].winnerTeam = teamOEscolhido
        }

        // Procura na Final
        val indexF = tournamentEngine.matchesFinals.indexOfFirst { it.idMatch == match.idMatch }
        if (indexF != -1) {
            tournamentEngine.matchesFinals[indexF].winnerTeam = teamOEscolhido
        }

        // 2. AGORA O PULO DO GATO: Para o Compose entender que os ITEMS mudaram,
        // precisamos recriar os wrappers dos confrontos no StateFlow mapeando para instâncias frescas
        _uiState.value = TournamentUiState(
            matchesRound1 = tournamentEngine.matchesRound1.map { it.copy() },
            matchesRound2Winners = tournamentEngine.matchesRound2Winners.map { it.copy() },
            matchesRound2Losers = tournamentEngine.matchesRound2Losers.map { it.copy() },
            matchesLastChance = tournamentEngine.matchesLastChance.map { it.copy() },
            matchesQuarterFinals = tournamentEngine.matchesQuarterFinals.map { it.copy() },
            matchesSemiFinals = tournamentEngine.matchesSemiFinals.map { it.copy() },
            matchesFinals = tournamentEngine.matchesFinals.map { it.copy() }
        )
    }

    fun avancarParaRodada2() {
        tournamentEngine.generateRound2()
        atualizarEstado()
    }

    fun avancarParaLastChance() {
        tournamentEngine.generateLastChance()
        atualizarEstado()
    }

    fun avancarParaQuartas() {
        tournamentEngine.generateQuarterFinals()
        atualizarEstado()
    }

    fun avancarParaSemiFinais() {
        tournamentEngine.generateSemiFinals()
        atualizarEstado()
    }

    fun avancarParaFinal() {
        tournamentEngine.generateFinals()
        atualizarEstado()
    }

    fun finalizarTorneio() {
        tournamentEngine.defineChampion()
        atualizarEstado()
    }
}
