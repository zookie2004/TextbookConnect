package com.example.textbookconnect.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.textbookconnect.R

class ChatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chat)
        
        val mainView = findViewById<android.view.View>(R.id.divider).parent as android.view.View
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<ImageView>(R.id.back_button).setOnClickListener {
            finish()
        }

        val messageInput: EditText = findViewById(R.id.et_message_input)
        val btnSend: Button = findViewById(R.id.btn_send)

        btnSend.setOnClickListener {
            val message = messageInput.text.toString().trim()
            
            if (message.isEmpty()) {
                Toast.makeText(this, "Enter message", Toast.LENGTH_SHORT).show()
            } else {
                // Requirement: Show "Inquiry Sent" Toast
                Toast.makeText(this, "Inquiry Sent", Toast.LENGTH_SHORT).show()
                messageInput.text.clear()
            }
        }
    }
}
