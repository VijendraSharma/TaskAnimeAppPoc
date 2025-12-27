package com.example.animetaskpoc.data.remote

import com.example.animetaskpoc.data.model.AnimeDetailDto
import com.example.animetaskpoc.data.model.AnimeDto
import retrofit2.http.GET
import retrofit2.http.Path

interface AnimeApiService {

    @GET("v4/top/anime")
    suspend fun getTopAnime(): ApiResponse<List<AnimeDto>>

    @GET("v4/anime/{id}")
    suspend fun getAnimeDetail(@Path("id") id: Int): ApiResponse<AnimeDetailDto>
}