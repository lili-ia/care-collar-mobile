package com.example.carecollar_mobile.data.repository

import com.example.carecollar_mobile.data.remote.api.CollarApi
import com.example.carecollar_mobile.data.remote.dto.BindCollarBySerialRequest
import com.example.carecollar_mobile.data.remote.dto.CollarDeviceResponse
import com.example.carecollar_mobile.domain.model.CollarDevice
import com.example.carecollar_mobile.domain.repository.CollarRepository
import com.example.carecollar_mobile.util.ApiResult

class CollarRepositoryImpl(private val api: CollarApi) : CollarRepository {

    override suspend fun getPetCollars(petId: String): ApiResult<List<CollarDevice>> = safeCall {
        api.getPetCollars(petId).let { r ->
            if (r.isSuccessful) ApiResult.Success(r.body()!!.map { it.toDomain() })
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    override suspend fun bindCollarBySerial(petId: String, serialNumber: String): ApiResult<Unit> = safeCall {
        api.bindCollarBySerial(BindCollarBySerialRequest(petId, serialNumber)).let { r ->
            if (r.isSuccessful) ApiResult.Success(Unit)
            else ApiResult.Error("Error ${r.code()}", r.code())
        }
    }

    private fun CollarDeviceResponse.toDomain() = CollarDevice(
        id = id,
        petId = petId,
        serialNumber = serialNumber,
        lastConnection = lastConnection,
        batteryLevel = batteryLevel,
    )

    private suspend fun <T> safeCall(block: suspend () -> ApiResult<T>): ApiResult<T> =
        runCatching { block() }.getOrElse { ApiResult.Error(it.message ?: "Network error") }
}
