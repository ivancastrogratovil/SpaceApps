package com.example.spaceapps.data.remote

import retrofit2.http.GET

interface SpaceXApi {
    @GET("v4/rockets")
    suspend fun getRockets(): List<RocketDto>
}
