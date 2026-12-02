package com.geral.pruebatecnica.domiain.uc

import com.geral.pruebatecnica.domiain.repository.INamesRepository
import javax.inject.Inject

class GetAllNamesUC @Inject constructor(
   val iNamesRepository: INamesRepository
) {
   suspend fun getAllNames(): Result<List<String>> {
       return iNamesRepository.getAllNames()
   }

}