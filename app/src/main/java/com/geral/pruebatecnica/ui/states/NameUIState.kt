package com.geral.pruebatecnica.ui.states

sealed interface NameUIState {
    data object loading: NameUIState
    data class success(val names:List<String>): NameUIState
    data class error(val error: Throwable): NameUIState
}