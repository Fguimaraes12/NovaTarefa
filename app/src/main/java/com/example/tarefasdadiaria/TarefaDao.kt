package com.example.tarefasnovas
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NovaTarefaDao {
    @Query("SELECT * FROM novas_tarefas ORDER BY id ASC")
    fun observarTodas(): Flow<List<NovaTarefa>>

    @Insert
    suspend fun inserir(novaTarefa: NovaTarefa): Long

    @Query("UPDATE novas_tarefas SET concluida = :concluida WHERE id = :id")
    suspend fun atualizarConclusao(id: Int, concluida: Boolean): Int
}