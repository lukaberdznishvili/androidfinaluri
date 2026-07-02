package com.example.movies.ui.add

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.movies.data.local.MovieDatabase
import com.example.movies.data.local.MovieEntity
import com.example.movies.data.preferences.PreferencesManager
import com.example.movies.data.repository.MovieRepository
import com.example.movies.databinding.FragmentAddMovieBinding
import com.example.movies.ui.movies.MoviesViewModel
import com.example.movies.ui.movies.MoviesViewModelFactory

class AddMovieFragment : Fragment() {

    private var _binding: FragmentAddMovieBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: MoviesViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddMovieBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val db = MovieDatabase.getDatabase(requireContext())
        val prefs = PreferencesManager(requireContext())
        val repo = MovieRepository(db.movieDao(), prefs)
        viewModel = ViewModelProvider(this, MoviesViewModelFactory(repo))[MoviesViewModel::class.java]

        binding.btnSave.setOnClickListener {
            val title = binding.editTitle.text.toString().trim()
            val genre = binding.editGenre.text.toString().trim()
            val yearStr = binding.editYear.text.toString().trim()
            val ratingStr = binding.editRating.text.toString().trim()

            if (title.isEmpty() || genre.isEmpty() || yearStr.isEmpty() || ratingStr.isEmpty()) {
                Toast.makeText(requireContext(), "All fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val year = yearStr.toIntOrNull()
            val rating = ratingStr.toFloatOrNull()

            if (year == null || rating == null || rating < 0f || rating > 10f) {
                Toast.makeText(requireContext(), "Invalid year or rating (0–10)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.addMovie(MovieEntity(title = title, genre = genre, year = year, rating = rating))
            findNavController().popBackStack()
        }

        binding.btnCancel.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
