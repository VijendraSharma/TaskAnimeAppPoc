package com.example.animetaskpoc.viewmodel


import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.animetaskpoc.data.model.AnimeEntity
import com.example.animetaskpoc.data.repository.AnimeRepository
import com.example.animetaskpoc.utils.Resource
import kotlinx.coroutines.launch

class AnimeListViewModel(
    private val repository: AnimeRepository
) : ViewModel() {

    private val _animeList = MutableLiveData<Resource<List<AnimeEntity>>>()
    val animeList: LiveData<Resource<List<AnimeEntity>>> = _animeList

    fun loadAnimeList() {
        viewModelScope.launch {
            _animeList.postValue(Resource.Loading)
            val result = repository.getAnimeList()
            _animeList.postValue(result)
        }
    }
}