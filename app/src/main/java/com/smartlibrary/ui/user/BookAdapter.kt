package com.smartlibrary.ui.user

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.smartlibrary.data.model.Book
import com.smartlibrary.databinding.ItemBookHorizontalBinding
import com.smartlibrary.databinding.ItemBookVerticalBinding

class BookAdapter(
    private var books: List<Book>,
    private val isHorizontal: Boolean = false,
    private val onItemClick: (Book) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemViewType(position: Int): Int {
        return if (isHorizontal) 0 else 1
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == 0) {
            val binding = ItemBookHorizontalBinding.inflate(inflater, parent, false)
            HorizontalViewHolder(binding)
        } else {
            val binding = ItemBookVerticalBinding.inflate(inflater, parent, false)
            VerticalViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val book = books[position]
        if (holder is HorizontalViewHolder) {
            holder.bind(book)
        } else if (holder is VerticalViewHolder) {
            holder.bind(book)
        }
    }

    override fun getItemCount(): Int = books.size

    fun updateData(newBooks: List<Book>) {
        books = newBooks
        notifyDataSetChanged()
    }

    inner class HorizontalViewHolder(private val binding: ItemBookHorizontalBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(book: Book) {
            binding.tvBookTitle.text = book.title
            binding.tvBookAuthor.text = book.author
            binding.root.setOnClickListener { onItemClick(book) }
        }
    }

    inner class VerticalViewHolder(private val binding: ItemBookVerticalBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(book: Book) {
            binding.tvBookTitle.text = book.title
            binding.tvBookAuthor.text = book.author
            binding.tvBookCategory.text = book.category
            binding.root.setOnClickListener { onItemClick(book) }
        }
    }
}
