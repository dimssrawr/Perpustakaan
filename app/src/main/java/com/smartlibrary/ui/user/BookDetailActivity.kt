package com.smartlibrary.ui.user

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.smartlibrary.R
import com.smartlibrary.data.database.AppDatabase
import com.smartlibrary.data.model.Book
import com.smartlibrary.data.model.Loan
import com.smartlibrary.data.repository.LibraryRepository
import com.smartlibrary.databinding.ActivityBookDetailBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding
    private lateinit var repository: LibraryRepository
    private var bookId: Int = -1
    private var userId: Int = -1
    private var username: String = ""
    
    private var currentBook: Book? = null
    private var activeLoan: Loan? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        bookId = intent.getIntExtra("book_id", -1)
        
        // Get user session info
        val sharedPref = getSharedPreferences("smart_library_prefs", Context.MODE_PRIVATE)
        userId = sharedPref.getInt("user_id", -1)
        username = sharedPref.getString("username", "") ?: ""

        val database = AppDatabase.getDatabase(this, lifecycleScope)
        repository = LibraryRepository(database.userDao(), database.bookDao(), database.loanDao())

        if (bookId != -1) {
            loadBookDetails()
        } else {
            Toast.makeText(this, "Buku tidak ditemukan!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun loadBookDetails() {
        lifecycleScope.launch {
            currentBook = repository.getBookById(bookId)
            currentBook?.let { book ->
                binding.tvBookTitle.text = book.title
                binding.tvBookAuthor.text = book.author
                binding.tvBookPublisher.text = "Penerbit: ${book.publisher}"
                binding.tvBookCategory.text = book.category
                binding.tvBookStock.text = "Stok: ${book.stock}"
                binding.tvBookDescription.text = book.description

                // Check loan status for this user
                activeLoan = repository.getActiveLoan(userId, book.id)
                setupActionButton(book)
            }
        }
    }

    private fun setupActionButton(book: Book) {
        if (activeLoan != null) {
            // Already borrowed, show "Kembalikan"
            binding.btnBorrowBook.text = getString(R.string.btn_return)
            binding.btnBorrowBook.setBackgroundColor(ContextCompat.getColor(this, R.color.status_red))
            binding.btnBorrowBook.setOnClickListener {
                processReturn()
            }
        } else {
            // Not borrowed, show "Pinjam"
            binding.btnBorrowBook.text = getString(R.string.btn_borrow)
            binding.btnBorrowBook.setBackgroundColor(ContextCompat.getColor(this, R.color.primary))
            
            if (book.stock > 0) {
                binding.btnBorrowBook.isEnabled = true
                binding.btnBorrowBook.setOnClickListener {
                    processBorrow()
                }
            } else {
                binding.btnBorrowBook.text = "Stok Habis"
                binding.btnBorrowBook.isEnabled = false
            }
        }
    }

    private fun processBorrow() {
        val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
        lifecycleScope.launch {
            val success = repository.borrowBook(userId, username, bookId, currentDate)
            if (success) {
                Toast.makeText(this@BookDetailActivity, getString(R.string.txt_borrow_success), Toast.LENGTH_SHORT).show()
                loadBookDetails()
            } else {
                Toast.makeText(this@BookDetailActivity, getString(R.string.txt_borrow_out_of_stock), Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun processReturn() {
        val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
        val loan = activeLoan ?: return
        lifecycleScope.launch {
            val success = repository.returnBook(loan.id, currentDate)
            if (success) {
                Toast.makeText(this@BookDetailActivity, "Buku berhasil dikembalikan!", Toast.LENGTH_SHORT).show()
                loadBookDetails()
            } else {
                Toast.makeText(this@BookDetailActivity, "Gagal mengembalikan buku.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
