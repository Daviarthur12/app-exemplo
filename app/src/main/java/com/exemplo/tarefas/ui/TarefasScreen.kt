package com.exemplo.tarefas.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.exemplo.tarefas.R

@Composable
fun TarefasScreen(vm: TarefaViewModel = viewModel()) {
    val estado by vm.estado.collectAsStateWithLifecycle()

    // safeDrawingPadding: nao deixa o conteudo ficar atras da barra de status e de gestos.
    Box(Modifier.fillMaxSize().safeDrawingPadding()) {
    // Sem else: se alguem criar um estado novo, o codigo nao compila ate tratar ele.
    when (val e = estado) {
        is UiState.Carregando -> Centro {
            CircularProgressIndicator()
            Text(stringResource(R.string.carregando), Modifier.padding(top = 12.dp))
        }
        is UiState.Vazio -> Centro {
            Text(stringResource(R.string.vazio))
            Button(onClick = vm::carregar, Modifier.padding(top = 12.dp)) {
                Text(stringResource(R.string.atualizar))
            }
        }
        is UiState.Erro -> Centro {
            Text(stringResource(R.string.erro_titulo), style = MaterialTheme.typography.titleMedium)
            Text(stringResource(R.string.erro_detalhe))
            Button(onClick = vm::carregar, Modifier.padding(top = 12.dp)) {
                Text(stringResource(R.string.tentar_novamente))
            }
        }
        is UiState.Sucesso -> LazyColumn(contentPadding = PaddingValues(16.dp)) {
            items(e.tarefas, key = { it.id }) { t ->
                Text(
                    text = (if (t.concluida) "✔ " else "○ ") + t.titulo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { vm.alternar(t.id, t.concluida) }
                        .padding(vertical = 8.dp)
                )
            }
        }
    }
    }
}

@Composable
private fun Centro(conteudo: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        content = conteudo
    )
}
