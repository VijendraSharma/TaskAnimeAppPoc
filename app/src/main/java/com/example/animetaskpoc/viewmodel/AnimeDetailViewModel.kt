package com.example.animetaskpoc.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.example.animetaskpoc.data.repository.AnimeRepository
import com.example.animetaskpoc.utils.Resource

class AnimeDetailViewModel(
    private val repository: AnimeRepository
) : ViewModel() {

    fun getAnimeDetail(id: Int) = liveData {
        emit(Resource.Loading)
        emit(repository.getAnimeDetail(id))
    }
}
