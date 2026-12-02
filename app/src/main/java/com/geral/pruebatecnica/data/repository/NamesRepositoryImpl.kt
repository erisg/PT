package com.geral.pruebatecnica.data.repository

import com.geral.pruebatecnica.data.network.ApiService
import com.geral.pruebatecnica.domiain.repository.INamesRepository
import javax.inject.Inject

class NamesRepositoryImpl @Inject constructor(
    val apiService: ApiService
): INamesRepository {

    override suspend fun getAllNames(): Result<List<String>> {
       return try {
           Result.success(apiService.getAllCategories())
       } catch (e: Exception) {
           Result.failure(exception = e)
       }
    }

}