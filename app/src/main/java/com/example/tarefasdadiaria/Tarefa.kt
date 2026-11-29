package com.example.tarefasnovas
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "novas_tarefas")
data class NovaTarefa(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val descricao: String = "",
    val concluida: Boolean = false
)
