package com.example.movies.ui.movies;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/example/movies/ui/movies/MoviesViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/movies/data/repository/MovieRepository;", "(Lcom/example/movies/data/repository/MovieRepository;)V", "movies", "Landroidx/lifecycle/LiveData;", "", "Lcom/example/movies/data/local/MovieEntity;", "getMovies", "()Landroidx/lifecycle/LiveData;", "sortOrder", "", "getSortOrder", "addMovie", "Lkotlinx/coroutines/Job;", "movie", "deleteMovie", "setSortOrder", "order", "toggleFavorite", "app_debug"})
public final class MoviesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.example.movies.data.repository.MovieRepository repository = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.lang.String> sortOrder = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.example.movies.data.local.MovieEntity>> movies = null;
    
    public MoviesViewModel(@org.jetbrains.annotations.NotNull
    com.example.movies.data.repository.MovieRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.lang.String> getSortOrder() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.example.movies.data.local.MovieEntity>> getMovies() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.Job addMovie(@org.jetbrains.annotations.NotNull
    com.example.movies.data.local.MovieEntity movie) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.Job deleteMovie(@org.jetbrains.annotations.NotNull
    com.example.movies.data.local.MovieEntity movie) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.Job toggleFavorite(@org.jetbrains.annotations.NotNull
    com.example.movies.data.local.MovieEntity movie) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.Job setSortOrder(@org.jetbrains.annotations.NotNull
    java.lang.String order) {
        return null;
    }
}