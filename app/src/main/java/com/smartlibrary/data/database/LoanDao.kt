package com.smartlibrary.data.database

import androidx.room.*
import com.smartlibrary.data.model.Loan
import kotlinx.coroutines.flow.Flow

@Dao
interface LoanDao {
    @Query("SELECT * FROM loans WHERE userId = :userId ORDER BY id DESC")
    fun getLoansByUserIdFlow(userId: Int): Flow<List<Loan>>

    @Query("SELECT * FROM loans ORDER BY id DESC")
    fun getAllLoansFlow(): Flow<List<Loan>>

    @Query("SELECT COUNT(*) FROM loans WHERE status = 'BORROWED'")
    fun getActiveLoanCountFlow(): Flow<Int>

    @Query("SELECT COUNT(*) FROM loans")
    fun getTotalLoanCountFlow(): Flow<Int>

    @Query("SELECT * FROM loans WHERE id = :id LIMIT 1")
    suspend fun getLoanById(id: Int): Loan?

    @Query("SELECT * FROM loans WHERE userId = :userId AND bookId = :bookId AND status = 'BORROWED' LIMIT 1")
    suspend fun getActiveLoan(userId: Int, bookId: Int): Loan?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLoan(loan: Loan): Long

    @Update
    suspend fun updateLoan(loan: Loan)
}
