package com.example.pr4

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var counterButton = 0
    private var counterImage = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val button : Button = findViewById(R.id.button)
        val textView : TextView = findViewById(R.id.textView)
        button.setOnClickListener {
            textView.text = getString(R.string.hello_friend)
        }
        val  buttonClicker : Button = findViewById(R.id.buttonCounter)
        buttonClicker.setOnClickListener {
            textView.text = getString(R.string.clicked_times, ++counterButton)
        }
        val imageClicker : ImageView = findViewById(R.id.imageView)
        val textView2 : TextView = findViewById(R.id.textView2)
        imageClicker.setOnClickListener {
            textView2.text = getString(R.string.image_clicked_times, ++counterImage)
        }
    }
}