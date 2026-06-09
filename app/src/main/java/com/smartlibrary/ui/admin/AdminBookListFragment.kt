package com.smartlibrary.ui.admin

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.model.Book
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.databinding.FragmentAdminBookListBinding
import kotlinx.coroutines.launch

class AdminBookListFragment : Fragment() {

    private var _binding: FragmentAdminBookListBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: LibraryRepository
    private lateinit var adapter: AdminBookAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminBookListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Repository
        val database = AppDatabase.getDatabase(requireContext(), lifecycleScope)
        repository = LibraryRepository(database.userDao(), database.bookDao(), database.loanDao())

        setupRecyclerView()
        setupListeners()
        observeBooks()
    }

    private fun setupRecyclerView() {
        adapter = AdminBookAdapter(
            books = emptyList(),
            onEditClick = { book ->
                val intent = Intent(requireContext(), AddEditBookActivity::class.java).apply {
                    putExtra("book_id", book.id)
                }
                startActivity(intent)
            },
            onDeleteClick = { book ->
                showDeleteConfirmationDialog(book)
            }
        )

        binding.rvAdminBooks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@AdminBookListFragment.adapter
        }
    }

    private fun setupListeners() {
        binding.fabAddBook.setOnClickListener {
            startActivity(Intent(requireContext(), AddEditBookActivity::class.java))
        }
    }

    private fun observeBooks() {
        lifecycleScope.launch {
            repository.allBooksFlow.collect { books ->
                adapter.updateData(books)
                if (books.isEmpty()) {
                    binding.tvEmptyBooks.visibility = View.VISIBLE
                    binding.rvAdminBooks.visibility = View.GONE
                } else {
                    binding.tvEmptyBooks.visibility = View.GONE
                    binding.rvAdminBooks.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun showDeleteConfirmationDialog(book: Book) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Buku")
            .setMessage("Apakah Anda yakin ingin menghapus buku '${book.title}'?")
            .setPositiveButton("Hapus") { _, _ ->
                lifecycleScope.launch {
                    repository.deleteBook(book)
                    Toast.makeText(requireContext(), "Buku berhasil dihapus!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
