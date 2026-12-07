package com.example.meuapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TelaMeusEsmaltes : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tela_meus_esmaltes)

        // Configuração dos botões do topo
        findViewById<ImageButton>(R.id.btnVoltar).setOnClickListener {
            finish()
        }
        findViewById<ImageButton>(R.id.btnHome).setOnClickListener {
            startActivity(Intent(this, TelaHome::class.java))
        }
        findViewById<ImageButton>(R.id.btnAvancar).setOnClickListener {
            startActivity(Intent(this, TelaListaDesejos::class.java))
        }

        // IDs dos ícones de "Check" (certos) no XML
        val check1 = findViewById<ImageView>(R.id.check1)
        val check2 = findViewById<ImageView>(R.id.check2)
        val check3 = findViewById<ImageView>(R.id.check3)
        val check4 = findViewById<ImageView>(R.id.check4)
        val check5 = findViewById<ImageView>(R.id.check5)
        val check6 = findViewById<ImageView>(R.id.check6)

        // Configuração dos cliques nos ícones de Check exibindo a mensagem
        check1?.setOnClickListener { Toast.makeText(this, "Esmalte Astral selecionado!", Toast.LENGTH_SHORT).show() }
        check2?.setOnClickListener { Toast.makeText(this, "Esmalte Desejo selecionado!", Toast.LENGTH_SHORT).show() }
        check3?.setOnClickListener { Toast.makeText(this, "Esmalte Azulivre Mente selecionado!", Toast.LENGTH_SHORT).show() }
        check4?.setOnClickListener { Toast.makeText(this, "Esmalte Querer selecionado!", Toast.LENGTH_SHORT).show() }
        check5?.setOnClickListener { Toast.makeText(this, "Esmalte Descomplicado selecionado!", Toast.LENGTH_SHORT).show() }
        check6?.setOnClickListener { Toast.makeText(this, "Esmalte Royal selecionado!", Toast.LENGTH_SHORT).show() }
    }
}