package com.example.textbookconnect.activities

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.textbookconnect.R
import com.example.textbookconnect.models.Book
import com.example.textbookconnect.adapters.BookAdapter
import com.google.android.material.bottomnavigation.BottomNavigationView

class SearchBooksActivity : AppCompatActivity() {
    
    private lateinit var bookAdapter: BookAdapter
    private var allBooks: List<Book> = listOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search_books)
        
        val mainView = findViewById<android.view.View>(R.id.divider).parent as android.view.View
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupNavigation()
        setupSearchLogic()
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = findViewById(R.id.search_results_recycler)
        
        // Sample data for demo
        allBooks = listOf(
            Book("1", "Software Engineering", "Ian Sommerville", 450.0, R.drawable.logo,
                "A comprehensive guide to software engineering, covering all aspects of the software lifecycle."),
            Book("2", "Kotlin Programming", "Josh Skeen", 300.0, R.drawable.logo,
                "Learn Kotlin programming from scratch with this practical and easy-to-follow guide."),
            Book("3", "Clean Code", "Robert C. Martin", 550.0, R.drawable.logo,
                "A handbook of agile software craftsmanship, providing tips for writing better code."),
            Book("4", "The Pragmatic Programmer", "Andrew Hunt", 600.0, R.drawable.logo,
                "A collection of tips and tricks for becoming a more efficient and effective programmer."),
            Book("5", "Design Patterns", "Erich Gamma", 700.0, R.drawable.logo,
                "The classic book on design patterns, essential for any serious software developer."),
            Book("6", "Introduction to Algorithms", "Thomas H. Cormen", 850.0, R.drawable.logo,
                "A thorough introduction to algorithms and data structures, widely used as a textbook.")
        )

        bookAdapter = BookAdapter(allBooks)
        recyclerView.adapter = bookAdapter
    }

    private fun setupNavigation() {
        val navView: BottomNavigationView = findViewById(R.id.bottom_navigation)
        navView.selectedItemId = R.id.navigation_search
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
                R.id.navigation_search -> true
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupSearchLogic() {
        val searchBar: EditText = findViewById(R.id.search_bar)
        searchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterBooks(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterBooks(query: String) {
        val filteredList = if (query.isEmpty()) {
            allBooks
        } else {
            allBooks.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.author.contains(query, ignoreCase = true)
            }
        }
        bookAdapter.updateData(filteredList)
    }
}
