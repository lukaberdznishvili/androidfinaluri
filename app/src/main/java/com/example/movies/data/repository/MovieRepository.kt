package com.example.movies.data.repository

import com.example.movies.data.local.MovieDao
import com.example.movies.data.local.MovieEntity
import com.example.movies.data.preferences.PreferencesManager
import kotlinx.coroutines.flow.Flow

class MovieRepository(
    private val dao: MovieDao,
    private val preferencesManager: PreferencesManager
) {
    val allMovies = dao.getAllMovies()
    val favoriteMovies = dao.getFavoriteMovies()
    val moviesByRating = dao.getMoviesSortedByRating()
    val sortOrder: Flow<String> = preferencesManager.sortOrderFlow

    suspend fun insert(movie: MovieEntity) = dao.insertMovie(movie)
    suspend fun update(movie: MovieEntity) = dao.updateMovie(movie)
    suspend fun delete(movie: MovieEntity) = dao.deleteMovie(movie)
    suspend fun saveSortOrder(order: String) = preferencesManager.saveSortOrder(order)
}
