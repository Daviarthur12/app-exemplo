package com.exemplo.tarefas.data

import com.exemplo.tarefas.data.local.TarefaDao
import com.exemplo.tarefas.data.local.TarefaEntity
import com.exemplo.tarefas.data.remote.TarefaApi

class TarefaRepository(private val api: TarefaApi, private val dao: TarefaDao) {

    // Busca na internet, salva no Room e devolve o que esta no banco.
    suspend fun atualizar(): List<TarefaEntity> {
        val remotas = api.buscarTarefas().map { TarefaEntity(it.id, it.title, it.completed) }
        dao.salvar(remotas)
        return dao.listar()
    }

    // Marca ou desmarca a tarefa no banco local.
    suspend fun marcar(id: Int, concluida: Boolean): List<TarefaEntity> {
        dao.marcar(id, concluida)
        return dao.listar()
    }
}
