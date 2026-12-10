package com.exemplo.tarefas.ui

import com.exemplo.tarefas.data.local.TarefaEntity

// Os quatro estados da tela. Sealed: o when precisa tratar todos.
sealed interface UiState {
    data object Carregando : UiState
    data object Vazio : UiState
    data class Erro(val mensagem: String) : UiState
    data class Sucesso(val tarefas: List<TarefaEntity>) : UiState
}
