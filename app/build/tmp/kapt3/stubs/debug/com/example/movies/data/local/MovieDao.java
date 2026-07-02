package com.example.movies.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0019\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000e"}, d2 = {"Lcom/example/movies/data/local/MovieDao;", "", "deleteMovie", "", "movie", "Lcom/example/movies/data/local/MovieEntity;", "(Lcom/example/movies/data/local/MovieEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMovies", "Landroidx/lifecycle/LiveData;", "", "getFavoriteMovies", "getMoviesSortedByRating", "insertMovie", "updateMovie", "app_debug"})
@androidx.room.Dao
public abstract interface MovieDao {
    
    @androidx.room.Query(value = "SELECT * FROM movies ORDER BY title ASC")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<java.util.List<com.example.movies.data.local.MovieEntity>> getAllMovies();
    
    @androidx.room.Query(value = "SELECT * FROM movies WHERE isFavorite = 1 ORDER BY title ASC")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<java.util.List<com.example.movies.data.local.MovieEntity>> getFavoriteMovies();
    
    @androidx.room.Query(value = "SELECT * FROM movies ORDER BY rating DESC")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<java.util.List<com.example.movies.data.local.MovieEntity>> getMoviesSortedByRating();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertMovie(@org.jetbrains.annotations.NotNull
    com.example.movies.data.local.MovieEntity movie, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateMovie(@org.jetbrains.annotations.NotNull
    com.example.movies.data.local.MovieEntity movie, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteMovie(@org.jetbrains.annotations.NotNull
    com.example.movies.data.local.MovieEntity movie, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}