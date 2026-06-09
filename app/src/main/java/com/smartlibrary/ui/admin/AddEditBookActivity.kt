package com.smartlibrary.ui.admin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.smartlibrary.R
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.model.Book
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.databinding.ActivityAddEditBookBinding
import kotlinx.coroutines.launch

class AddEditBookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditBookBinding
    private lateinit var repository: LibraryRepository
    private var bookId: Int = -1
    private var isEditMode = false
    private var currentBook: Book? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditBookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        val database = AppDatabase.getDatabase(this, lifecycleScope)
        repository = LibraryRepository(database.userDao(), database.bookDao(), database.loanDao())

        bookId = intent.getIntExtra("book_id", -1)
        isEditMode = bookId != -1

        if (isEditMode) {
            binding.toolbar.title = getString(R.string.title_edit_book)
            loadBookData()
        } else {
            binding.toolbar.title = getString(R.string.title_add_book)
        }

        binding.btnSaveBook.setOnClickListener {
            saveBook()
        }
    }

    private fun loadBookData() {
        lifecycleScope.launch {
            currentBook = repository.getBookById(bookId)
            currentBook?.let { book ->
                binding.etTitle.setText(book.title)
                binding.etAuthor.setText(book.author)
                binding.etPublisher.setText(book.publisher)
                binding.etCategory.setText(book.category)
                binding.etStock.setText(book.stock.toString())
                binding.etDescription.setText(book.description)
            }
        }
    }

    private fun saveBook() {
        val title = binding.etTitle.text.toString().trim()
        val author = binding.etAuthor.text.toString().trim()
        val publisher = binding.etPublisher.text.toString().trim()
        val category = binding.etCategory.text.toString().trim()
        val stockStr = binding.etStock.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()

        if (title.isEmpty() || author.isEmpty() || publisher.isEmpty() || category.isEmpty() || stockStr.isEmpty()) {
            Toast.makeText(this, "Semua field wajib diisi, kecuali deskripsi!", Toast.LENGTH_SHORT).show()
            return
        }

        val stock = stockStr.toIntOrNull()
        if (stock == null || stock < 0) {
            Toast.makeText(this, "Stok harus berupa angka positif!", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            if (isEditMode) {
                currentBook?.let { oldBook ->
                    val updatedBook = oldBook.copy(
                        title = title,
                        author = author,
                        publisher = publisher,
                        category = category,
                        stock = stock,
                        description = description
                    )
                    repository.updateBook(updatedBook)
                    Toast.makeText(this@AddEditBookActivity, "Buku berhasil diperbarui!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            } else {
                val newBook = Book(
                    title = title,
                    author = author,
                    publisher = publisher,
                    category = category,
                    stock = stock,
                    description = description
                )
                repository.insertBook(newBook)
                Toast.makeText(this@AddEditBookActivity, "Buku berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
