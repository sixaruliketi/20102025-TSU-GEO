package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val finishBtn = findViewById<Button>(R.id.screen2FinishBtn)
        val checkBox = findViewById<CheckBox>(R.id.screen2RememberMeCheckBox)

        //პირველი Activity-დან Email-ის წამოღება
//        val email = intent.extras?.getString("EMAIL")
        val email = intent.getStringExtra("EMAIL")

        var checkBoxValue = false

        finishBtn.setOnClickListener {

            checkBoxValue = checkBox.isChecked

            val intent = Intent(this, FinalActivity::class.java)

            intent.putExtra("VALUE",checkBoxValue)
            intent.putExtra("EMAIL",email)

            startActivity(intent)

        }
    }
}