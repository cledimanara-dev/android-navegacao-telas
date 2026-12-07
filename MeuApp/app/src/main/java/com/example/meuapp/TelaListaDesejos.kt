package com.example.meuapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TelaListaDesejos : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tela_lista_desejos)

        val btnVoltar = findViewById<ImageButton>(R.id.btnVoltar)
        val btnHome = findViewById<ImageButton>(R.id.btnHome)
        val btnAvancar = findViewById<ImageButton>(R.id.btnAvancar)

        // Volta para a tela anterior (Meus Esmaltes)
        btnVoltar?.setOnClickListener { 
            val intent = Intent(this, TelaMeusEsmaltes::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        // Volta para a primeira tela (Login) sem desconectar a conta
        btnHome?.setOnClickListener {
            irParaLogin()
        }

        // Avança para a próxima tela (Lojinha)
        btnAvancar?.setOnClickListener { 
            val intent = Intent(this, TelaLojinha::class.java)
            startActivity(intent)
        }

        // IDs dos corações (ImageViews com drawable ic_favorite no XML)
        val fav1 = findViewById<ImageView>(R.id.fav1)
        val fav2 = findViewById<ImageView>(R.id.fav2)
        val fav3 = findViewById<ImageView>(R.id.fav3)
        val fav4 = findViewById<ImageView>(R.id.fav4)
        val fav5 = findViewById<ImageView>(R.id.fav5)
        val fav6 = findViewById<ImageView>(R.id.fav6)

        // Configuração dos cliques nos corações exibindo a mensagem solicitada ao contrário
        fav1?.setOnClickListener { Toast.makeText(this, "Item adicionado na lista de desejos!", Toast.LENGTH_SHORT).show() }
        fav2?.setOnClickListener { Toast.makeText(this, "Item adicionado na lista de desejos!", Toast.LENGTH_SHORT).show() }
        fav3?.setOnClickListener { Toast.makeText(this, "Item adicionado na lista de desejos!", Toast.LENGTH_SHORT).show() }
        fav4?.setOnClickListener { Toast.makeText(this, "Item adicionado na lista de desejos!", Toast.LENGTH_SHORT).show() }
        fav5?.setOnClickListener { Toast.makeText(this, "Item adicionado na lista de desejos!", Toast.LENGTH_SHORT).show() }
        fav6?.setOnClickListener { Toast.makeText(this, "Item adicionado na lista de desejos!", Toast.LENGTH_SHORT).show() }
    }

    private fun irParaLogin() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }
}