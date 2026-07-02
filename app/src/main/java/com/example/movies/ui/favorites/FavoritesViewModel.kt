package com.example.movies.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.movies.data.local.MovieEntity
import com.example.movies.data.repository.MovieRepository
import kotlinx.coroutines.launch

class FavoritesViewModel(private val repository: MovieRepository) : ViewModel() {

    val favoriteMovies = repository.favoriteMovies

    fun toggleFavorite(movie: MovieEntity) = viewModelScope.launch {
        repository.update(movie.copy(isFavorite = !movie.isFavorite))
    }

    fun deleteMovie(movie: MovieEntity) = viewModelScope.launch {
        repository.delete(movie)
    }
}

class FavoritesViewModelFactory(private val repository: MovieRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FavoritesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FavoritesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}
