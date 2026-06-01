package com.example.appuniversitario

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContatoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contato)

        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvTelefone = findViewById<TextView>(R.id.tvTelefone)
        val tvRedes = findViewById<TextView>(R.id.tvRedes)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        tvEmail.text = "aluno@email.com"
        tvTelefone.text = "(33) 99999-9999"
        tvRedes.text = "@aluno_univale"

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}
