package com.example.movies.ui.movies

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.example.movies.data.local.MovieEntity
import com.example.movies.data.repository.MovieRepository
import kotlinx.coroutines.launch

class MoviesViewModel(private val repository: MovieRepository) : ViewModel() {

    val sortOrder: LiveData<String> = repository.sortOrder.asLiveData()

    val movies: LiveData<List<MovieEntity>> = sortOrder.switchMap { order ->
        if (order == "rating") repository.moviesByRating
        else repository.allMovies
    }

    fun addMovie(movie: MovieEntity) = viewModelScope.launch {
        repository.insert(movie)
    }

    fun deleteMovie(movie: MovieEntity) = viewModelScope.launch {
        repository.delete(movie)
    }

    fun toggleFavorite(movie: MovieEntity) = viewModelScope.launch {
        repository.update(movie.copy(isFavorite = !movie.isFavorite))
    }

    fun setSortOrder(order: String) = viewModelScope.launch {
        repository.saveSortOrder(order)
    }
}

class MoviesViewModelFactory(private val repository: MovieRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MoviesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MoviesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}
