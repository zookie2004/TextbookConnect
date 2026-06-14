package com.example.textbookconnect.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.textbookconnect.R
import com.example.textbookconnect.models.Book

class CartAdapter(
    private var cartList: MutableList<Book>,
    private val onCartUpdated: (Double) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivBookCover: ImageView = view.findViewById(R.id.iv_book_cover)
        val tvBookTitle: TextView = view.findViewById(R.id.tv_book_title)
        val tvBookPrice: TextView = view.findViewById(R.id.tv_book_price)
        val ivRemove: ImageView = view.findViewById(R.id.iv_remove)
        // Hidden for simplicity in this task
        init {
            view.findViewById<View>(R.id.layout_quantity).visibility = View.GONE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart_book, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val book = cartList[position]
        holder.tvBookTitle.text = book.title
        holder.tvBookPrice.text = "R ${String.format("%.2f", book.price)}"
        
        if (book.imageResourceId != 0) {
            holder.ivBookCover.setImageResource(book.imageResourceId)
        } else {
            holder.ivBookCover.setImageResource(R.drawable.logo)
        }

        holder.ivRemove.setOnClickListener {
            cartList.removeAt(position)
            notifyDataSetChanged()
            calculateTotal()
        }
    }

    override fun getItemCount(): Int = cartList.size

    fun calculateTotal() {
        val total = cartList.sumOf { it.price }
        onCartUpdated(total)
    }
}
