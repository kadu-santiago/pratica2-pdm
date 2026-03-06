package com.example.pratica2pdm

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val botao: Button = findViewById(R.id.buttonClique)

        botao.setOnClickListener{
            Toast.makeText(this, "Bem-vind ao meu App!", Toast.LENGTH_LONG)
    }
    }
}