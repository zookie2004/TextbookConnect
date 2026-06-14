package com.example.textbookconnect.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.textbookconnect.R
import com.example.textbookconnect.models.Book
import com.example.textbookconnect.activities.BookDetailActivity

class BookAdapter(private var bookList: List<Book>) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    private var fullBookList: List<Book> = bookList

    class BookViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivBookImage: ImageView = view.findViewById(R.id.iv_book_image)
        val tvBookTitle: TextView = view.findViewById(R.id.tv_book_title)
        val tvBookAuthor: TextView = view.findViewById(R.id.tv_book_author)
        val tvBookPrice: TextView = view.findViewById(R.id.tv_book_price)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_listing, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = bookList[position]
        holder.tvBookTitle.text = book.title
        holder.tvBookAuthor.text = book.author
        holder.tvBookPrice.text = "R ${String.format("%.2f", book.price)}"
        
        if (book.imageResourceId != 0) {
            holder.ivBookImage.setImageResource(book.imageResourceId)
        } else {
            holder.ivBookImage.setImageResource(R.drawable.logo)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, BookDetailActivity::class.java)
            intent.putExtra("BOOK_DATA", book)
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = bookList.size

    fun filter(query: String) {
        val filteredList = if (query.isEmpty()) {
            fullBookList
        } else {
            fullBookList.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.author.contains(query, ignoreCase = true)
            }
        }
        bookList = filteredList
        notifyDataSetChanged()
    }
    
    fun updateData(newList: List<Book>) {
        fullBookList = newList
        bookList = newList
        notifyDataSetChanged()
    }
}
