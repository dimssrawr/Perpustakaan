package com.smartlibrary.ui.user

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.data.model.Book
import com.smartlibrary.databinding.FragmentSearchBinding
import kotlinx.coroutines.launch

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: LibraryRepository
    private lateinit var adapter: BookAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = AppDatabase.getDatabase(requireContext(), lifecycleScope)
        repository = LibraryRepository(
            database.userDao(),
            database.bookDao(),
            database.loanDao()
        )

        setupRecyclerView()
        setupSearchInput()
        loadInitialData()
    }

    private fun setupRecyclerView() {
        adapter = BookAdapter(emptyList(), isHorizontal = false) { book ->
            val intent = Intent(requireContext(), BookDetailActivity::class.java).apply {
                putExtra("book_id", book.id)
            }
            startActivity(intent)
        }

        binding.rvSearchResults.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@SearchFragment.adapter
        }
    }

    private fun setupSearchInput() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                performSearch(s.toString().trim())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun loadInitialData() {
        lifecycleScope.launch {
            repository.allBooksFlow.collect { books ->
                if (binding.etSearch.text.toString().trim().isEmpty()) {
                    updateList(books)
                }
            }
        }
    }

    private fun performSearch(query: String) {
        if (query.isEmpty()) {
            lifecycleScope.launch {
                val allBooks = repository.searchBooks("")
                updateList(allBooks)
            }
            return
        }

        lifecycleScope.launch {
            val results = repository.searchBooks(query)
            updateList(results)
        }
    }

    private fun updateList(books: List<Book>) {
        adapter.updateData(books)

        if (books.isEmpty()) {
            binding.tvEmptyState.visibility = View.VISIBLE
            binding.rvSearchResults.visibility = View.GONE
        } else {
            binding.tvEmptyState.visibility = View.GONE
            binding.rvSearchResults.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}