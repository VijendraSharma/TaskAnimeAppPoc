package com.example.animetaskpoc.data.model

data class AnimeDto(
    val mal_id: Int,
    val title: String,
    val episodes: Int?,
    val score: Double?,
    val images: Images
)

data class Images(val jpg: Jpg)
data class Jpg(val image_url: String)