package com.example.movies.ui.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.movies.data.local.MovieDatabase
import com.example.movies.data.preferences.PreferencesManager
import com.example.movies.data.repository.MovieRepository
import com.example.movies.databinding.FragmentFavoritesBinding
import com.example.movies.ui.movies.MovieAdapter

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: FavoritesViewModel
    private lateinit var adapter: MovieAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val db = MovieDatabase.getDatabase(requireContext())
        val prefs = PreferencesManager(requireContext())
        val repo = MovieRepository(db.movieDao(), prefs)
        viewModel = ViewModelProvider(this, FavoritesViewModelFactory(repo))[FavoritesViewModel::class.java]

        adapter = MovieAdapter(
            onFavoriteClick = { viewModel.toggleFavorite(it) },
            onDeleteClick = {
                viewModel.deleteMovie(it)
                Toast.makeText(requireContext(), "Deleted", Toast.LENGTH_SHORT).show()
            }
        )

        binding.recyclerFavorites.adapter = adapter

        viewModel.favoriteMovies.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            binding.textEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
