package com.example.meuapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.material.button.MaterialButton
import com.google.firebase.auth.FirebaseAuth

class TelaHome : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tela_home)

        val iconHome = findViewById<ImageView>(R.id.iconHome)
        val btnMinhaColecao = findViewById<MaterialButton>(R.id.btnMinhaColecao)
        val btnListaDesejos = findViewById<MaterialButton>(R.id.btnListaDesejos)
        val btnLojinha = findViewById<MaterialButton>(R.id.btnLojinha)
        val btnSair = findViewById<MaterialButton>(R.id.btnSair)

        // Clique na casinha (ic_home) apenas volta para a tela de login sem desconectar
        iconHome.setOnClickListener {
            irParaLogin()
        }

        btnMinhaColecao.setOnClickListener {
            val intent = Intent(this, TelaMeusEsmaltes::class.java)
            startActivity(intent)
        }

        btnListaDesejos.setOnClickListener {
            val intent = Intent(this, TelaListaDesejos::class.java)
            startActivity(intent)
        }

        btnLojinha.setOnClickListener {
            val intent = Intent(this, TelaLojinha::class.java)
            startActivity(intent)
        }

        // O botão de sair é o único que deve desconectar a conta
        btnSair.setOnClickListener {
            desconectarESair()
        }
    }

    private fun irParaLogin() {
        // Volta para a tela inicial mantendo a sessão
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }

    private fun desconectarESair() {
        // Desconectar do Firebase Auth
        FirebaseAuth.getInstance().signOut()

        // Desconectar do Google Sign-In para permitir escolher outra conta depois
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).build()
        GoogleSignIn.getClient(this, gso).signOut().addOnCompleteListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}