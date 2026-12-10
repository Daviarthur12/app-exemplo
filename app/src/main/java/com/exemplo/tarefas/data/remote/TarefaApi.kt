package com.exemplo.tarefas.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class TarefaDto(val id: Int, val title: String, val completed: Boolean)

interface TarefaApi {
    @GET("todos?_limit=20")
    suspend fun buscarTarefas(): List<TarefaDto>

    companion object {
        fun criar(): TarefaApi = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TarefaApi::class.java)
    }
}
