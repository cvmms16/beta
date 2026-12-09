package com.example.beta.repository

import com.example.beta.dao.OnibusDao
import com.example.beta.model.Onibus

class OnibusRepository(private val dao: OnibusDao) {

    // Buscar os ônibus.
    suspend fun listarOnibus() = dao.listarOnibus()

    // Cadastrar ônibus.
    suspend fun inserirOnibus(onibus: Onibus) =
        dao.inserirOnibus(onibus)

    // Atualizar ônibus.
    suspend fun atualizarOnibus(onibus: Onibus) =
        dao.atualizarOnibus(onibus)

    // Excluir ônibus.
    suspend fun excluirOnibus(onibus: Onibus) =
        dao.excluirOnibus(onibus)
}
