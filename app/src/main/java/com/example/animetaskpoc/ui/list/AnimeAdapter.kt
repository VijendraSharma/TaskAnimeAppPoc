package com.example.animetaskpoc.ui.list

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.animetaskpoc.R
import com.example.animetaskpoc.data.model.AnimeEntity
import com.example.animetaskpoc.databinding.ItemAnimeBinding

class AnimeAdapter(
    private val click: (AnimeEntity) -> Unit
) : RecyclerView.Adapter<AnimeAdapter.ViewHolder>() {

    private val list = mutableListOf<AnimeEntity>()

    fun submit(data: List<AnimeEntity>) {
        list.clear()
        list.addAll(data)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAnimeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount() = list.size

    inner class ViewHolder(
        private val binding: ItemAnimeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(anime: AnimeEntity) {
            binding.titleText.text = anime.title
            binding.episodeText.text = "Episodes: ${anime.episodes ?: "N/A"}"
            binding.ratingText.text = "Rating: ${anime.rating ?: "N/A"}"
            if(anime.poster.isNotEmpty()) {
                Glide.with(binding.posterImage).load(anime.poster).into(binding.posterImage)
            } else {
                binding.posterImage.setImageResource(R.drawable.image_placeholder)
            }
            binding.root.setOnClickListener {
                click(anime)
            }
        }
    }
}
