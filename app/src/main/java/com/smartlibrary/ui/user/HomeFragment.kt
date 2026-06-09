package com.smartlibrary.ui.user

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: LibraryRepository
    private lateinit var featuredAdapter: BookAdapter
    private lateinit var allAdapter: BookAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Repository
        val database = AppDatabase.getDatabase(requireContext(), lifecycleScope)
        repository = LibraryRepository(database.userDao(), database.bookDao(), database.loanDao())

        // Load greeting
        val sharedPref = requireActivity().getSharedPreferences("smart_library_prefs", Context.MODE_PRIVATE)
        val fullName = sharedPref.getString("user_fullname", "Pengguna")
        binding.tvGreeting.text = getString(com.smartlibrary.R.string.greeting_user, fullName)

        setupRecyclerViews()
        observeBooks()
    }

    private fun setupRecyclerViews() {
        // Featured recycler
        featuredAdapter = BookAdapter(emptyList(), isHorizontal = true) { book ->
            openBookDetail(book.id)
        }
        binding.rvFeaturedBooks.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = featuredAdapter
        }

        // All books recycler
        allAdapter = BookAdapter(emptyList(), isHorizontal = false) { book ->
            openBookDetail(book.id)
        }
        binding.rvAllBooks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = allAdapter
        }
    }

    private fun observeBooks() {
        lifecycleScope.launch {
            repository.featuredBooksFlow.collect { books ->
                featuredAdapter.updateData(books)
            }
        }

        lifecycleScope.launch {
            repository.allBooksFlow.collect { books ->
                allAdapter.updateData(books)
            }
        }
    }

    private fun openBookDetail(bookId: Int) {
        val intent = Intent(requireContext(), BookDetailActivity::class.java).apply {
            putExtra("book_id", bookId)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
