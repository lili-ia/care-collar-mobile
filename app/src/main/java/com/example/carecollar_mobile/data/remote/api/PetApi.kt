package com.example.carecollar_mobile.data.remote.api

import com.example.carecollar_mobile.data.remote.dto.CreatePetRequest
import com.example.carecollar_mobile.data.remote.dto.PetResponse
import com.example.carecollar_mobile.data.remote.dto.UpdatePetRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface PetApi {

    @GET("api/pets")
    suspend fun getPets(): Response<List<PetResponse>>

    @GET("api/pets/{id}")
    suspend fun getPetById(@Path("id") id: String): Response<PetResponse>

    @POST("api/pets")
    suspend fun createPet(@Body request: CreatePetRequest): Response<PetResponse>

    @PUT("api/pets/{id}")
    suspend fun updatePet(@Path("id") id: String, @Body request: UpdatePetRequest): Response<PetResponse>

    @DELETE("api/pets/{id}")
    suspend fun deletePet(@Path("id") id: String): Response<Unit>
}
