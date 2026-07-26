package io.github.eugenezzf.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    val api: EplApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://fixturedownload.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(EplApiService::class.java)
    }
}
