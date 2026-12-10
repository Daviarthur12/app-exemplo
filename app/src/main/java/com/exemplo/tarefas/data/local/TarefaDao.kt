package com.exemplo.tarefas.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface TarefaDao {
    @Query("SELECT * FROM tarefas ORDER BY id")
    suspend fun listar(): List<TarefaEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun salvar(tarefas: List<TarefaEntity>)

    @Query("UPDATE tarefas SET concluida = :concluida WHERE id = :id")
    suspend fun marcar(id: Int, concluida: Boolean)
}
