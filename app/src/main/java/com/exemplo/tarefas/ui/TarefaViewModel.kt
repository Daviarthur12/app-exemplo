package com.exemplo.tarefas.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.exemplo.tarefas.data.TarefaRepository
import com.exemplo.tarefas.data.local.AppDatabase
import com.exemplo.tarefas.data.remote.TarefaApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TarefaViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = TarefaRepository(TarefaApi.criar(), AppDatabase.get(app).tarefaDao())

    private val _estado = MutableStateFlow<UiState>(UiState.Carregando)
    val estado: StateFlow<UiState> = _estado

    init { carregar() }

    fun carregar() {
        _estado.value = UiState.Carregando
        viewModelScope.launch {
            _estado.value = try {
                val tarefas = repo.atualizar()
                if (tarefas.isEmpty()) UiState.Vazio else UiState.Sucesso(tarefas)
            } catch (e: Exception) {
                UiState.Erro(e.message ?: "erro desconhecido")
            }
        }
    }
}
