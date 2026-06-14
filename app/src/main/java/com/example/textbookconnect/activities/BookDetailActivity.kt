package com.example.textbookconnect.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.textbookconnect.R
import com.example.textbookconnect.models.Book
import com.google.android.material.bottomnavigation.BottomNavigationView

class BookDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_book_detail)
        
        val mainView = findViewById<android.view.View>(R.id.divider).parent as android.view.View
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val book = intent.getSerializableExtra("BOOK_DATA") as? Book
        
        if (book != null) {
            displayBookDetails(book)
        }

        findViewById<ImageView>(R.id.back_button).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btn_add_to_cart).setOnClickListener {
            Toast.makeText(this, "${book?.title} added to cart!", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btn_chat_seller).setOnClickListener {
            startActivity(Intent(this, ChatActivity::class.java))
        }

        setupNavigation()
    }

    private fun displayBookDetails(book: Book) {
        val ivBookCover = findViewById<ImageView>(R.id.iv_book_cover)
        val tvTitle = findViewById<TextView>(R.id.tv_book_title)
        val tvAuthor = findViewById<TextView>(R.id.tv_author)
        val tvPrice = findViewById<TextView>(R.id.tv_price)
        val tvDescription = findViewById<TextView>(R.id.tv_description)

        tvTitle.text = book.title
        tvAuthor.text = book.author
        tvPrice.text = "R ${String.format("%.2f", book.price)}"
        tvDescription.text = book.description
        
        if (book.imageResourceId != 0) {
            ivBookCover.setImageResource(book.imageResourceId)
        } else {
            ivBookCover.setImageResource(R.drawable.logo)
        }
    }

    private fun setupNavigation() {
        val navView: BottomNavigationView = findViewById(R.id.bottom_navigation)
        navView.selectedItemId = 0 // No item selected for detail view
        navView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_listings -> {
                    startActivity(Intent(this, AllListingsActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_add -> {
                    startActivity(Intent(this, AddBookActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_search -> {
                    startActivity(Intent(this, SearchBooksActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}
