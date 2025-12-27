package com.example.animetaskpoc.ui.detail

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.animetaskpoc.R
import com.example.animetaskpoc.data.local.AnimeDatabase
import com.example.animetaskpoc.data.remote.RetrofitBuilder
import com.example.animetaskpoc.data.repository.AnimeRepository
import com.example.animetaskpoc.databinding.ActivityAnimeDetailBinding
import com.example.animetaskpoc.utils.NetworkHelper
import com.example.animetaskpoc.utils.Resource
import com.example.animetaskpoc.viewmodel.AnimeDetailViewModel
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem

class AnimeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAnimeDetailBinding
    private lateinit var viewModel: AnimeDetailViewModel
    private var exoPlayer: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAnimeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val animeId = intent.getIntExtra("anime_id", -1)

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
                    return AnimeDetailViewModel(repository) as T
                }
            }
        )[AnimeDetailViewModel::class.java]

        viewModel.getAnimeDetail(animeId).observe(this) { state ->
            when (state) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.posterImage.visibility = View.GONE
                    binding.titleText.visibility = View.GONE
                    binding.genreText.visibility = View.GONE
                    binding.ratingText.visibility = View.GONE
                    binding.episodeText.visibility = View.GONE
                    binding.synopsisText.visibility = View.GONE
                }

                is Resource.Success -> {
                    binding.errorText.visibility = View.GONE
                    binding.progressBar.visibility = View.GONE

                    binding.posterImage.visibility = View.VISIBLE
                    binding.titleText.visibility = View.VISIBLE
                    binding.genreText.visibility = View.VISIBLE
                    binding.ratingText.visibility = View.VISIBLE
                    binding.episodeText.visibility = View.VISIBLE
                    binding.synopsisText.visibility = View.VISIBLE
                    val anime = state.data
                    binding.titleText.text = anime.title
                    binding.synopsisText.text = anime.synopsis ?: "No synopsis available"
                    binding.ratingText.text = anime.score?.toString() ?: "N/A"
                    binding.episodeText.text = anime.episodes?.toString() ?: "Unknown"

                    val genres = anime.genres.joinToString { it.name }
                    binding.genreText.text = genres

                    if (anime.trailer.youtube_id != null) {
                        binding.posterImage.visibility = View.GONE
                        binding.playerView.visibility = View.VISIBLE
                        playTrailer(anime.trailer.youtube_id)
                    } else {
                        binding.playerView.visibility = View.GONE
                        binding.posterImage.visibility = View.VISIBLE
                        Glide.with(binding.posterImage).load(anime.images.jpg.image_url)
                            .placeholder(R.drawable.image_placeholder).into(binding.posterImage)
                    }
                }

                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.posterImage.visibility = View.GONE
                    binding.titleText.visibility = View.GONE
                    binding.genreText.visibility = View.GONE
                    binding.ratingText.visibility = View.GONE
                    binding.episodeText.visibility = View.GONE
                    binding.synopsisText.visibility = View.GONE

                    binding.errorText.visibility = View.VISIBLE
                    binding.errorText.text = state.message
                }
            }
        }
    }

    private fun playTrailer(youtubeId: String) {
        exoPlayer = ExoPlayer.Builder(this).build()
        binding.playerView.player = exoPlayer

        val mediaItem =
            MediaItem.fromUri("https://www.youtube.com/watch?v=$youtubeId")
        exoPlayer?.setMediaItem(mediaItem)
        exoPlayer?.prepare()
        exoPlayer?.play()
    }

    override fun onDestroy() {
        super.onDestroy()
        exoPlayer?.release()
    }
}
