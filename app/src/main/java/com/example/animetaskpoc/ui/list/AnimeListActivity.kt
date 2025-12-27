package com.example.animetaskpoc.ui.list

import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.animetaskpoc.data.local.AnimeDatabase
import com.example.animetaskpoc.data.remote.RetrofitBuilder
import com.example.animetaskpoc.data.repository.AnimeRepository
import com.example.animetaskpoc.databinding.ActivityAnimeListBinding
import com.example.animetaskpoc.ui.detail.AnimeDetailActivity
import com.example.animetaskpoc.utils.NetworkHelper
import com.example.animetaskpoc.utils.Resource
import com.example.animetaskpoc.viewmodel.AnimeListViewModel


class AnimeListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAnimeListBinding
    private lateinit var viewModel: AnimeListViewModel
    private lateinit var adapter: AnimeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAnimeListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupViewModel()
        observeAnimeList()
        viewModel.loadAnimeList()

    }

    private fun setupRecyclerView() {
        adapter = AnimeAdapter { anime ->
            val intent = Intent(this, AnimeDetailActivity::class.java)
            intent.putExtra("anime_id", anime.id)
            startActivity(intent)
        }
        binding.recyclerView.adapter = adapter
    }

    private fun setupViewModel() {
        val database = AnimeDatabase.get(this)
        val apiService = RetrofitBuilder.apiService()
        val networkHelper = NetworkHelper(this)

        val repository = AnimeRepository(
            api = apiService,
            dao = database.animeDao(),
            network = networkHelper
        )

        viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return AnimeListViewModel(repository) as T
                }
            }
        )[AnimeListViewModel::class.java]
    }

    private fun observeAnimeList() {
        viewModel.animeList.observe(this) { state ->
            when (state) {
                is Resource.Loading -> {
                    binding.errorMessage.visibility = View.GONE
                    binding.progressBar.visibility = View.VISIBLE
                    binding.recyclerView.visibility = View.GONE
                }

                is Resource.Success -> {
                    binding.errorMessage.visibility = View.GONE
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerView.visibility = View.VISIBLE
                    adapter.submit(state.data)
                }

                is Resource.Error -> {
                    binding.errorMessage.visibility = View.VISIBLE
                    binding.errorMessage.text = state.message
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerView.visibility = View.VISIBLE
                }
            }
        }
    }
}
