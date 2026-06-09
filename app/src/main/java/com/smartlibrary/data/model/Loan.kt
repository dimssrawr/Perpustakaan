package com.smartlibrary.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "loans")
data class Loan(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val username: String, // Cached for easy report viewing
    val bookId: Int,
    val bookTitle: String, // Cached for easy report viewing
    val loanDate: String,  // format: dd MMM yyyy
    val returnDate: String?, // format: dd MMM yyyy or null if not returned yet
    val status: String // "BORROWED" or "RETURNED"
)
