package com.example.turkcellintro.data

import com.example.turkcellintro.di.SupabaseClient
import com.example.turkcellintro.model.Todo
import io.github.jan.supabase.postgrest.postgrest

class TodoRepository {
    private val client = SupabaseClient.supabaseClient

    suspend fun getTodos(): List<Todo> {
        return client.postgrest["todos"].select().decodeList<Todo>()
    }

    suspend fun delete(id: Int) {
        client.postgrest["todos"].delete {
            filter { eq("id", id) }
        }
    }

    suspend fun addTodo(title: String) {
        val newTodo = mapOf("title" to title)
        client.postgrest["todos"].insert(newTodo)
    }
}