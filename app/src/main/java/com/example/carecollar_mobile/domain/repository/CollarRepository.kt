package com.example.carecollar_mobile.domain.repository

import com.example.carecollar_mobile.domain.model.CollarDevice
import com.example.carecollar_mobile.util.ApiResult

interface CollarRepository {
    suspend fun getPetCollars(petId: String): ApiResult<List<CollarDevice>>
    suspend fun bindCollarBySerial(petId: String, serialNumber: String): ApiResult<Unit>
}
