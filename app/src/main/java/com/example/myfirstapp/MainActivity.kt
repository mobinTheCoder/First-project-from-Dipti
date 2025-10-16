package com.example.myfirstapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var inputOne: EditText
    private lateinit var inputTwo: EditText
    private lateinit var calculateBtn: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        inputOne = findViewById(R.id.inputSecondTV)
        inputTwo = findViewById(R.id.inputSecondET)
        calculateBtn = findViewById(R.id.calculateBtn)
        calculateBtn.setOnClickListener {
            val numOne = inputOne.text.toString().toInt()
            val numTwo = inputTwo.text.toString().toInt()
            val result = numOne+numTwo
            Toast.makeText(this,"result:$result", Toast.LENGTH_SHORT).show()
        }

    }
}