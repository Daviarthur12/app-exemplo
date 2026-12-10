package com.exemplo.tarefas.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tarefas")
data class TarefaEntity(
    @PrimaryKey val id: Int,
    val titulo: String,
    val concluida: Boolean
)
