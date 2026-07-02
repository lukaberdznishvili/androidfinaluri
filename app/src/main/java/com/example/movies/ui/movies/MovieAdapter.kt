package com.example.movies.ui.movies

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.movies.R
import com.example.movies.data.local.MovieEntity
import com.example.movies.databinding.ItemMovieBinding

class MovieAdapter(
    private val onFavoriteClick: (MovieEntity) -> Unit,
    private val onDeleteClick: (MovieEntity) -> Unit
) : ListAdapter<MovieEntity, MovieAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: MovieEntity) {
            binding.textTitle.text = movie.title
            binding.textGenre.text = movie.genre
            binding.textYear.text = movie.year.toString()
            binding.textRating.text = "★ ${movie.rating}"

            val starIcon = if (movie.isFavorite) R.drawable.ic_star_filled else R.drawable.ic_star_outline
            binding.btnFavorite.setImageResource(starIcon)

            binding.btnFavorite.setOnClickListener { onFavoriteClick(movie) }
            binding.btnDelete.setOnClickListener { onDeleteClick(movie) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<MovieEntity>() {
        override fun areItemsTheSame(oldItem: MovieEntity, newItem: MovieEntity) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: MovieEntity, newItem: MovieEntity) =
            oldItem == newItem
    }
}
