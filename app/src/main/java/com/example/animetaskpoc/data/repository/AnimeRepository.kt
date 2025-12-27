package com.example.animetaskpoc.data.repository

import com.example.animetaskpoc.data.local.AnimeDao
import com.example.animetaskpoc.data.model.AnimeDetailDto
import com.example.animetaskpoc.data.model.AnimeEntity
import com.example.animetaskpoc.data.remote.AnimeApiService
import com.example.animetaskpoc.utils.NetworkHelper
import com.example.animetaskpoc.utils.Resource


class AnimeRepository(
    private val api: AnimeApiService, private val dao: AnimeDao, private val network: NetworkHelper
) {
    suspend fun getAnimeList(): Resource<List<AnimeEntity>> {
        if (!network.isNetworkAvailable()) {
            val cached = dao.getAllAnime()
            return if (cached.isNotEmpty()) {
                Resource.Success(cached)
            } else {
                Resource.Error("No Internet & No cached data")
            }
        }

        return try {
            val response = api.getTopAnime().data

            val entities = response.map {
                AnimeEntity(
                    id = it.mal_id,
                    title = it.title,
                    episodes = it.episodes,
                    rating = it.score,
                    poster = it.images.jpg.image_url
                )
            }
            dao.clearAll()
            dao.insertAll(entities)

            Resource.Success(entities)

        } catch (e: Exception) {
            val cached = dao.getAllAnime()
            if (cached.isNotEmpty()) {
                Resource.Success(cached)
            } else {
                Resource.Error(e.message ?: "Something went wrong")
            }
        }
    }


    suspend fun getAnimeDetail(id: Int): Resource<AnimeDetailDto> {

        if (!network.isNetworkAvailable()) {
            return Resource.Error("No Internet")
        }

        return try {
            val response = api.getAnimeDetail(id)
            Resource.Success(response.data)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to load details")
        }
    }

}
