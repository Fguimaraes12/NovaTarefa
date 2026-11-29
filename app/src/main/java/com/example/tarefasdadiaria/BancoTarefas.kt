package com.example.tarefasnovas
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlin.concurrent.Volatile

@Database(
    entities = [NovaTarefa::class],
    version = 1,
    exportSchema = false
)
abstract class BancoTarefas : RoomDatabase() {
    abstract fun novaTarefaDao(): NovaTarefaDao

    companion object {
        @Volatile
        private var instancia: BancoTarefas? = null

        fun obterInstancia(contexto: Context): BancoTarefas {
            return instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    contexto.applicationContext,
                    BancoTarefas::class.java,
                    "novas_tarefas.db"
                ).build().also { bancoCriado ->
                    instancia = bancoCriado
                }
            }
        }
    }
}