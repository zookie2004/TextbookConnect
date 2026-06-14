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
import androidx.recyclerview.widget.RecyclerView
import com.example.textbookconnect.R
import com.example.textbookconnect.models.Book
import com.example.textbookconnect.adapters.CartAdapter
import com.google.android.material.bottomnavigation.BottomNavigationView

class CartActivity : AppCompatActivity() {

    private lateinit var cartAdapter: CartAdapter
    private var cartItems: MutableList<Book> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cart)
        
        val mainView = findViewById<android.view.View>(R.id.divider_top).parent as android.view.View
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupNavigation()
        
        findViewById<ImageView>(R.id.back_button).setOnClickListener {
            finish()
        }
        
        findViewById<Button>(R.id.btn_checkout).setOnClickListener {
            Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = findViewById(R.id.rv_cart_items)
        
        // Sample cart data
        cartItems = mutableListOf(
            Book("1", "Software Engineering", "Ian Sommerville", 450.0, R.drawable.logo)
        )

        cartAdapter = CartAdapter(cartItems) { total ->
            updateSummary(total)
        }
        recyclerView.adapter = cartAdapter
        cartAdapter.calculateTotal()
    }

    private fun updateSummary(total: Double) {
        val tvSubtotal = findViewById<TextView>(R.id.tv_subtotal_value)
        val tvTotal = findViewById<TextView>(R.id.tv_total_value)
        
        val formattedTotal = "R ${String.format("%.2f", total)}"
        tvSubtotal.text = formattedTotal
        tvTotal.text = formattedTotal
    }

    private fun setupNavigation() {
        val navView: BottomNavigationView = findViewById(R.id.bottom_navigation)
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
