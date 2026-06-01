package com.example.appuniversitario

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PerfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        val tvNome = findViewById<TextView>(R.id.tvNome)
        val tvCurso = findViewById<TextView>(R.id.tvCurso)
        val tvFaculdade = findViewById<TextView>(R.id.tvFaculdade)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        tvNome.text = "João Silva"
        tvCurso.text = "Sistemas de Informação"
        tvFaculdade.text = "Univale"

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}
