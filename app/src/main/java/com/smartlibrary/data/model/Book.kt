package com.smartlibrary.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val author: String,
    val publisher: String,
    val description: String,
    val category: String,
    val stock: Int,
    val imageUrl: String? = null
)
