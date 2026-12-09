package com.example.beta.dao

import androidx.room.*
import com.example.beta.model.Onibus

@Dao
interface OnibusDao {

    // Listar todos os ônibus cadastrados.
    @Query("SELECT * FROM onibus ORDER BY nome ASC")
    suspend fun listarOnibus(): List<Onibus>

    // Cadastrar um ônibus.
    @Insert
    suspend fun inserirOnibus(onibus: Onibus): Long

    // Atualizar os dados de um ônibus.
    @Update
    suspend fun atualizarOnibus(onibus: Onibus)

    // Excluir um ônibus.
    @Delete
    suspend fun excluirOnibus(onibus: Onibus)
}
