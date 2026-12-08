package com.example.beta

import androidx.activity.viewModels
import com.example.beta.viewmodel.ViagemViewModel
import com.example.beta.viewmodel.OnibusViewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.beta.model.Onibus
import com.example.beta.model.Pagamento
import com.example.beta.model.Passageiro
import com.example.beta.model.Reserva
import com.example.beta.model.Viagem
import java.util.Locale

private val Azul = Color(0xFF174A7E)
private val AzulClaro = Color(0xFF4D8FC7)
private val Amarelo = Color(0xFFFFC928)
private val Fundo = Color(0xFFF2F7FC)
private val Texto = Color(0xFF172B3A)
private val Cinza = Color(0xFF657586)

class MainActivity : ComponentActivity() {

    private val viewModel: ViagemViewModel by viewModels()
    private val onibusViewModel: OnibusViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Azul,
                    secondary = AzulClaro,
                    tertiary = Amarelo,
                    background = Fundo,
                    surface = Color.White,
                    onPrimary = Color.White,
                    onBackground = Texto,
                    onSurface = Texto
                )
            ) {
                BetaTurismo(viewModel, onibusViewModel)
            }
        }
    }
}

@Composable
fun BetaTurismo(
    viewModel: ViagemViewModel,
    onibusViewModel: OnibusViewModel
) {

    val viagensState by viewModel.viagensState.collectAsState()
    val onibusState by onibusViewModel.onibusState.collectAsState()

    val onibus = when (val estado = onibusState) {
        is UiState.Sucesso -> estado.dados
        else -> emptyList()
    }

    val viagens = when (val estado = viagensState) {
        is UiState.Sucesso -> estado.dados
        else -> emptyList()
    }

    val passageiros = remember { mutableStateListOf<Passageiro>() }
    val reservas = remember { mutableStateListOf<Reserva>() }
    val pagamentos = remember { mutableStateListOf<Pagamento>() }

    var tela by remember { mutableStateOf("inicio") }
    var menuAberto by remember { mutableStateOf(false) }
    var viagemSelecionadaId by remember { mutableIntStateOf(0) }
    var mostrarPassageiro by remember { mutableStateOf(false) }
    var mostrarReserva by remember { mutableStateOf(false) }
    var mostrarPagamento by remember { mutableStateOf(false) }
    var passageiroEditando by remember { mutableIntStateOf(0) }
    var busca by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }

    var passageirosState by remember {
        mutableStateOf<UiState<List<Passageiro>>>(UiState.Carregando)
    }
    var reservasState by remember {
        mutableStateOf<UiState<List<Reserva>>>(UiState.Carregando)
    }
    var pagamentosState by remember {
        mutableStateOf<UiState<List<Pagamento>>>(UiState.Carregando)
    }

    LaunchedEffect(passageiros.size, tela) {
        passageirosState = if (passageiros.isEmpty()) {
            UiState.Vazio
        } else {
            UiState.Sucesso(passageiros.toList())
        }
    }

    LaunchedEffect(reservas.size, tela) {
        reservasState = if (reservas.isEmpty()) {
            UiState.Vazio
        } else {
            UiState.Sucesso(reservas.toList())
        }
    }

    LaunchedEffect(pagamentos.size, tela) {
        pagamentosState = if (pagamentos.isEmpty()) {
            UiState.Vazio
        } else {
            UiState.Sucesso(pagamentos.toList())
        }
    }

    Scaffold(
        containerColor = Fundo,
        topBar = {
            Surface(color = Azul) {
                Column(
                    Modifier.fillMaxWidth().padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Beta Turismo",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text("Gestão de viagens", color = Color.White)
                }
            }
        },
        floatingActionButton = {
            if (tela == "inicio") Box {
                FloatingActionButton(
                    onClick = { menuAberto = true },
                    containerColor = Amarelo,
                    contentColor = Texto
                ) {
                    Text("+", fontSize = 28.sp)
                }

                DropdownMenu(
                    expanded = menuAberto,
                    onDismissRequest = { menuAberto = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Adicionar viagem") },
                        onClick = {
                            menuAberto = false
                            tela = "novaViagem"
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Adicionar ônibus") },
                        onClick = {
                            menuAberto = false
                            tela = "novoOnibus"
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Passageiros") },
                        onClick = {
                            menuAberto = false
                            tela = "passageiros"
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Reservas") },
                        onClick = {
                            menuAberto = false
                            tela = "reservas"
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Pagamentos") },
                        onClick = {
                            menuAberto = false
                            tela = "pagamentos"
                        }
                    )
                }
            }
        }
    ) { padding ->

        Column(
            Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {

            when (tela) {

                "inicio" -> {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Titulo("Viagens cadastradas")
                        TextButton(onClick = { tela = "frota" }) {
                            Text("Frota")
                        }
                    }

                    when (val estado = viagensState) {
                        UiState.Carregando ->
                            EstadoCarregando("Carregando viagens...")

                        UiState.Vazio ->
                            EstadoVazio("Você ainda não cadastrou nenhuma viagem.")

                        is UiState.Erro ->
                            EstadoErro(estado.mensagem)

                        is UiState.Sucesso -> {
                            val lista = estado.dados

                            if (lista.isEmpty()) {
                                EstadoVazio("Você ainda não cadastrou nenhuma viagem.")
                            } else {
                                LazyColumn(
                                    Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    items(lista) { viagem ->
                                        Card(Modifier.fillMaxWidth()) {
                                            Column(Modifier.padding(14.dp)) {
                                                Text(
                                                    "${viagem.origem} → ${viagem.destino}",
                                                    fontSize = 18.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Azul
                                                )
                                                Text(
                                                    "${viagem.nome} • Ida: ${viagem.ida} • Volta: ${viagem.volta}"
                                                )
                                                Text("Preço por passageiro: R$ ${viagem.preco}")

                                                Button(
                                                    onClick = {
                                                        viagemSelecionadaId = viagem.id
                                                        tela = "detalhes"
                                                    },
                                                    modifier = Modifier.fillMaxWidth()
                                                ) {
                                                    Text("Ver detalhes")
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    Button(
                        onClick = { tela = "reservas" },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Gerenciar reservas")
                    }

                    Spacer(Modifier.height(6.dp))

                    OutlinedButton(
                        onClick = { tela = "pagamentos" },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Gerenciar pagamentos")
                    }
                }

                "novaViagem" -> {
                    FormularioViagem(
                        onCancelar = { tela = "inicio" },
                        onSalvar = {
                            viewModel.salvarViagem(it)
                            tela = "inicio"
                        }
                    )
                }

                "novoOnibus" -> FormularioOnibus(
                    { tela = "inicio" }
                ) {
                    onibusViewModel.salvarOnibus(it)
                    tela = "frota"
                }

                "detalhes" -> {
                    val viagem = viagens.firstOrNull {
                        it.id == viagemSelecionadaId
                    }

                    Titulo(viagem?.nome ?: "Detalhes da viagem")

                    if (viagem != null) {
                        Text("${viagem.origem} → ${viagem.destino}")
                        Text("Ida: ${viagem.ida} | Volta: ${viagem.volta}")
                        Text("Preço: R$ ${viagem.preco}")
                    }

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = { tela = "reservas" },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Reservas e assentos")
                    }

                    OutlinedButton(
                        onClick = { tela = "pagamentos" },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Pagamentos")
                    }

                    BotaoVoltar { tela = "inicio" }
                }

                "frota" -> {
                    Titulo("Frota de ônibus")

                    when (val estado = onibusState) {
                        UiState.Carregando ->
                            EstadoCarregando("Carregando frota...")

                        UiState.Vazio ->
                            EstadoVazio("Nenhum ônibus cadastrado.")

                        is UiState.Erro ->
                            EstadoErro(estado.mensagem)

                        is UiState.Sucesso -> {
                            val lista = estado.dados

                            if (lista.isEmpty()) {
                                EstadoVazio("Nenhum ônibus cadastrado.")
                            } else {
                                LazyColumn(Modifier.weight(1f)) {
                                    items(lista) { bus ->
                                        Card(
                                            Modifier.fillMaxWidth().padding(bottom = 8.dp)
                                        ) {
                                            Column(Modifier.padding(12.dp)) {
                                                Text(
                                                    bus.nome,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    "Placa: ${bus.placa.ifBlank { "Não informada" }}"
                                                )
                                                Text(
                                                    "Assentos: ${bus.assentos} • Acessíveis: ${bus.acessiveis}"
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    BotaoVoltar { tela = "inicio" }
                }

                "passageiros" -> {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Titulo("Passageiros")
                        Button(
                            onClick = {
                                passageiroEditando = 0
                                mostrarPassageiro = true
                            }
                        ) {
                            Text("+ Adicionar")
                        }
                    }

                    OutlinedTextField(
                        busca,
                        { busca = it },
                        label = { Text("Buscar por nome ou CPF") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    when (val estado = passageirosState) {
                        UiState.Carregando ->
                            EstadoCarregando("Carregando passageiros...")

                        UiState.Vazio ->
                            EstadoVazio("Nenhum passageiro encontrado.")

                        is UiState.Erro ->
                            EstadoErro(estado.mensagem)

                        is UiState.Sucesso -> {
                            val lista = estado.dados.filter {
                                it.nome.contains(busca, true) ||
                                    it.cpf.contains(busca, true)
                            }

                            if (lista.isEmpty()) {
                                EstadoVazio("Nenhum passageiro encontrado.")
                            } else {
                                LazyColumn(
                                    Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(lista) { p ->
                                        Card(Modifier.fillMaxWidth()) {
                                            Column(Modifier.padding(12.dp)) {
                                                Text(
                                                    p.nome,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Azul
                                                )
                                                Text("CPF: ${p.cpf} • RG: ${p.rg}")

                                                Row(
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                                ) {
                                                    OutlinedButton(
                                                        onClick = {
                                                            passageiroEditando = p.id
                                                            mostrarPassageiro = true
                                                        },
                                                        modifier = Modifier.weight(1f)
                                                    ) {
                                                        Text("Editar")
                                                    }

                                                    OutlinedButton(
                                                        onClick = {
                                                            reservas.filter {
                                                                it.passageiroId == p.id
                                                            }.forEach { r ->
                                                                pagamentos.removeAll {
                                                                    it.reservaId == r.id
                                                                }
                                                                reservas.remove(r)
                                                            }
                                                            passageiros.remove(p)
                                                        },
                                                        modifier = Modifier.weight(1f)
                                                    ) {
                                                        Text("Excluir")
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    BotaoVoltar { tela = "inicio" }
                }

                "reservas" -> {
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Titulo("Reservas")
                        Button(
                            onClick = {
                                mensagem = ""
                                mostrarReserva = true
                     
