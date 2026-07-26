package io.github.eugenezzf.data.remote

import retrofit2.http.GET

interface EplApiService {
    @GET("feed/json/epl-2023")
    suspend fun getMatches(): List<MatchDto>
}
