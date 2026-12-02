package com.geral.pruebatecnica.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.geral.pruebatecnica.domiain.uc.GetAllNamesUC
import com.geral.pruebatecnica.ui.states.NameUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NameViewModel @Inject constructor(
    private val getAllNamesUC: GetAllNamesUC
): ViewModel() {
    private val _uiState = MutableStateFlow<NameUIState>(NameUIState.loading)
    val uiState : StateFlow<NameUIState> = _uiState

    init {
        getAllNames()
    }

    fun getAllNames(){
        viewModelScope.launch {
            _uiState.value = NameUIState.loading
            getAllNamesUC.getAllNames().onSuccess { names ->
                _uiState.value = NameUIState.success(names)
            }.onFailure { error ->
                _uiState.value = NameUIState.error(error)
            }
        }
    }
}