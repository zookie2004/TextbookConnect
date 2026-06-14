package com.example.textbookconnect.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.textbookconnect.R
import com.example.textbookconnect.models.Book
import com.example.textbookconnect.models.TextbookData
import com.example.textbookconnect.adapters.BookAdapter
import com.example.textbookconnect.viewmodels.BookViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView

class AllListingsActivity : AppCompatActivity() {

    private val viewModel: BookViewModel by viewModels()
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_all_listings)
        
        val mainView = findViewById<android.view.View>(R.id.divider).parent as android.view.View
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupNavigation()
        observeData()

        // Populate ViewModel with sample data for demonstration
        viewModel.books.value = TextbookData.books
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = findViewById(R.id.rv_all_listings)
        adapter = BookAdapter(emptyList())
        recyclerView.adapter = adapter
    }

    private fun observeData() {
        viewModel.books.observe(this) { books ->
            // Convert Textbook model to Book model for the adapter
            val bookList = books.map { textbook ->
                Book(
                    id = "",
                    title = textbook.title,
                    author = textbook.author,
                    price = textbook.price,
                    imageResourceId = textbook.image,
                    description = textbook.description
                )
            }
            adapter.updateData(bookList)
        }
    }

    private fun setupNavigation() {
        val navView: BottomNavigationView = findViewById(R.id.bottom_navigation)
        navView.selectedItemId = R.id.navigation_listings
        navView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }
                R.id.navigation_listings -> true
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
