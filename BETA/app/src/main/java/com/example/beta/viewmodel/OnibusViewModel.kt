
package com.example.beta.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.beta.R
import com.example.beta.UiState
import com.example.beta.data.AppDatabase
import com.example.beta.model.Onibus
import com.example.beta.repository.OnibusRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class OnibusViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).onibusDao()
    private val repository = OnibusRepository(dao)

    private val _onibusState =
        MutableStateFlow<UiState<List<Onibus>>>(UiState.Carregando)

    val onibusState = _onibusState.asStateFlow()

    init {
        carregarOnibus()
    }

    // Buscar os ônibus no banco.
    fun carregarOnibus() {
        viewModelScope.launch {
            _onibusState.value = UiState.Carregando

            try {
                val onibus = repository.listarOnibus()

                _onibusState.value =
                    if (onibus.isEmpty()) UiState.Vazio
                    else UiState.Sucesso(onibus)

            } catch (e: IOException) {
                _onibusState.value = UiState.Erro(
                    getApplication<Application>()
                        .getString(R.string.erro_conexao)
                )
            } catch (e: Exception) {
                _onibusState.value = UiState.Erro(
                    getApplication<Application>()
                        .getString(R.string.erro_generico)
                )
            }
        }
    }

    // Executar uma operação e atualizar a lista.
    private fun executarOperacao(operacao: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                operacao()
                carregarOnibus()
            } catch (e: IOException) {
                _onibusState.value = UiState.Erro(
                    getApplication<Application>()
                        .getString(R.string.erro_conexao)
                )
            } catch (e: Exception) {
                _onibusState.value = UiState.Erro(
                    getApplication<Application>()
                        .getString(R.string.erro_generico)
                )
            }
        }
    }

    // Cadastrar ônibus.
    fun salvarOnibus(onibus: Onibus) {
        executarOperacao {
            repository.inserirOnibus(onibus)
        }
    }

    // Atualizar ônibus.
    fun atualizarOnibus(onibus: Onibus) {
        executarOperacao {
            repository.atualizarOnibus(onibus)
        }
    }

    // Excluir ônibus.
    fun excluirOnibus(onibus: Onibus) {
        executarOperacao {
            repository.excluirOnibus(onibus)
        }
    }
}
