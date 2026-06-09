package com.smartlibrary.data.repository

import com.smartlibrary.data.database.UserDao
import com.smartlibrary.data.database.BookDao
import com.smartlibrary.data.database.LoanDao
import com.smartlibrary.data.model.User
import com.smartlibrary.data.model.Book
import com.smartlibrary.data.model.Loan
import kotlinx.coroutines.flow.Flow

class LibraryRepository(
    private val userDao: UserDao,
    private val bookDao: BookDao,
    private val loanDao: LoanDao
) {
    // User functions
    suspend fun getUserByUsername(username: String): User? = userDao.getUserByUsername(username)
    suspend fun getUserById(id: Int): User? = userDao.getUserById(id)
    suspend fun registerUser(user: User): Long = userDao.registerUser(user)

    // Book functions
    val allBooksFlow: Flow<List<Book>> = bookDao.getAllBooksFlow()
    val featuredBooksFlow: Flow<List<Book>> = bookDao.getFeaturedBooksFlow()
    suspend fun searchBooks(query: String): List<Book> = bookDao.searchBooks(query)
    suspend fun getBookById(id: Int): Book? = bookDao.getBookById(id)
    suspend fun insertBook(book: Book): Long = bookDao.insertBook(book)
    suspend fun updateBook(book: Book) = bookDao.updateBook(book)
    suspend fun deleteBook(book: Book) = bookDao.deleteBook(book)
    suspend fun getBookCount(): Int = bookDao.getBookCount()

    // Loan functions
    fun getLoansByUserIdFlow(userId: Int): Flow<List<Loan>> = loanDao.getLoansByUserIdFlow(userId)
    val allLoansFlow: Flow<List<Loan>> = loanDao.getAllLoansFlow()
    val activeLoanCountFlow: Flow<Int> = loanDao.getActiveLoanCountFlow()
    val totalLoanCountFlow: Flow<Int> = loanDao.getTotalLoanCountFlow()
    
    suspend fun getLoanById(id: Int): Loan? = loanDao.getLoanById(id)
    suspend fun getActiveLoan(userId: Int, bookId: Int): Loan? = loanDao.getActiveLoan(userId, bookId)
    
    suspend fun insertLoan(loan: Loan): Long = loanDao.insertLoan(loan)
    suspend fun updateLoan(loan: Loan) = loanDao.updateLoan(loan)

    // Transactional logic: Borrow book (checks stock, decrements stock, inserts loan)
    suspend fun borrowBook(userId: Int, username: String, bookId: Int, loanDate: String): Boolean {
        val book = bookDao.getBookById(bookId) ?: return false
        if (book.stock <= 0) return false
        
        // Decrement stock
        val updatedBook = book.copy(stock = book.stock - 1)
        bookDao.updateBook(updatedBook)
        
        // Create loan
        val loan = Loan(
            userId = userId,
            username = username,
            bookId = bookId,
            bookTitle = book.title,
            loanDate = loanDate,
            returnDate = null,
            status = "BORROWED"
        )
        loanDao.insertLoan(loan)
        return true
    }

    // Transactional logic: Return book (increments stock, updates loan return date & status)
    suspend fun returnBook(loanId: Int, returnDate: String): Boolean {
        val loan = loanDao.getLoanById(loanId) ?: return false
        if (loan.status == "RETURNED") return false
        
        val book = bookDao.getBookById(loan.bookId) ?: return false
        
        // Increment stock
        val updatedBook = book.copy(stock = book.stock + 1)
        bookDao.updateBook(updatedBook)
        
        // Update loan
        val updatedLoan = loan.copy(
            returnDate = returnDate,
            status = "RETURNED"
        )
        loanDao.updateLoan(updatedLoan)
        return true
    }
}
