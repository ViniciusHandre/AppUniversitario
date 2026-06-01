package com.example.appuniversitario

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPerfil = findViewById<Button>(R.id.btnPerfil)
        val btnContato = findViewById<Button>(R.id.btnContato)
        val btnSite = findViewById<Button>(R.id.btnSite)
        val btnEmail = findViewById<Button>(R.id.btnEmail)

        // Intent explícita: abre tela de Perfil
        btnPerfil.setOnClickListener {
            startActivity(Intent(this, PerfilActivity::class.java))
        }

        // Intent explícita: abre tela de Contato
        btnContato.setOnClickListener {
            startActivity(Intent(this, ContatoActivity::class.java))
        }

        // Intent implícita: abre navegador
        btnSite.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(intent)
        }

        // Intent implícita: abre app de e-mail
        btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:aluno@email.com"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "Contato do App")
            startActivity(intent)
        }
    }
}
