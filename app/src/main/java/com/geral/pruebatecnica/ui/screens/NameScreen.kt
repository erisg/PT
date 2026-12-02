package com.geral.pruebatecnica.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.geral.pruebatecnica.ui.states.NameUIState
import com.geral.pruebatecnica.ui.viewmodel.NameViewModel

@Composable
fun NameScreen(
    modifier: Modifier,
    viewModel: NameViewModel = hiltViewModel<NameViewModel>()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    NameScreenContent(
        uiState = uiState,
        onRetry = viewModel::getAllNames,
        modifier = modifier
    )
}

@Composable
fun NameScreenContent(
    uiState: NameUIState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        when(uiState){
            is NameUIState.loading -> CircularProgressIndicator()
            is NameUIState.success -> NameList(names = uiState.names)
            is NameUIState.error -> NameScreenErrorContent(uiState)
        }
    }
}


@Composable
fun NameScreenErrorContent(uiState: NameUIState.error) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = uiState.error.message ?: "Ocurrió un error")
    }
}

@Composable
fun NameList(names: List<String>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items = names, key = { it }) { name ->
            NameItem(name = name)
        }
    }
}
@Composable
fun NameItem(name: String) {
   Card(modifier = Modifier.fillMaxWidth()){
       Text(
           text = name.replaceFirstChar {it.uppercase()},
           style = MaterialTheme.typography.titleMedium,
           modifier = Modifier.padding(16.dp)
       )
   }
}



@Preview
@Composable
fun NameScreenContentPreview() {
    NameScreenContent(
        uiState = NameUIState.success(listOf("leon", "rosa")),
        onRetry = {}
    )
}
