package com.example.myapplication

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FinalActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_final)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        findViewById<TextView>(R.id.screen3IsCheckedTV).text = intent.getBooleanExtra("VALUE", false).toString()

        val emailTV = findViewById<TextView>(R.id.screen3EmailTV)
        val isCheckedTV = findViewById<TextView>(R.id.screen3IsCheckedTV)

        emailTV.text = intent.getStringExtra("EMAIL")
        isCheckedTV.text = intent.getBooleanExtra("VALUE", false).toString()
    }
}