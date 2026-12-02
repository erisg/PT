package com.geral.pruebatecnica.domiain.repository

interface INamesRepository {
    suspend fun getAllNames(): Result<List<String>>
}