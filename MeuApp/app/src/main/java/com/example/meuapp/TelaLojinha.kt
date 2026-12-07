package com.example.meuapp

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class TelaLojinha : AppCompatActivity() {

    private var quantidadeItensCarrinho = 0
    private lateinit var txtContadorCarrinho: TextView
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tela_lojinha)

        val btnVoltar = findViewById<ImageButton>(R.id.btnVoltar)
        val btnHome = findViewById<ImageButton>(R.id.btnHome)
        txtContadorCarrinho = findViewById(R.id.txtContadorCarrinho)

        // Botões dos esmaltes para incrementar o carrinho (+ de cada item)
        val btnAdd1 = findViewById<ImageView>(R.id.btnAdd1)
        val btnAdd2 = findViewById<ImageView>(R.id.btnAdd2)
        val btnAdd3 = findViewById<ImageView>(R.id.btnAdd3)
        val btnAdd4 = findViewById<ImageView>(R.id.btnAdd4)

        // Botões inferiores da lojinha
        val btnAdicionarCarrinho = findViewById<MaterialButton>(R.id.btnAdicionarCarrinho)
        val btnComprar = findViewById<MaterialButton>(R.id.btnComprar)

        // Carrega a quantidade atual salva no banco externo ao abrir a tela
        carregarCarrinhoDoBanco()

        // Ações de clique para somar 1 item ao carrinho e salvar no banco externo
        btnAdd1?.setOnClickListener { salvarItemNoCarrinhoBanco("Esmalte Cremoso Risqué - Lágrimas de Vênus") }
        btnAdd2?.setOnClickListener { salvarItemNoCarrinhoBanco("Esmalte Cremoso Risqué - Grão de Café") }
        btnAdd3?.setOnClickListener { salvarItemNoCarrinhoBanco("Esmalte Cremoso Impala - Delicado") }
        btnAdd4?.setOnClickListener { salvarItemNoCarrinhoBanco("Esmalte Cremoso Impala - Sorvete de céu azul") }
        btnAdicionarCarrinho?.setOnClickListener { salvarItemNoCarrinhoBanco("Produto Geral - Lojinha") }

        // Ação de clique do botão Comprar salvando o pedido final no banco externo
        btnComprar?.setOnClickListener {
            if (quantidadeItensCarrinho > 0) {
                salvarCompraNoBanco()
            } else {
                Toast.makeText(this, "Seu carrinho está vazio! Adicione produtos clicando no + antes de comprar.", Toast.LENGTH_SHORT).show()
            }
        }

        // Volta para a tela anterior (Lista de Desejos)
        btnVoltar?.setOnClickListener { 
            val intent = Intent(this, TelaListaDesejos::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
        
        btnHome?.setOnClickListener {
            irParaLogin()
        }
    }

    // Função para buscar e atualizar o contador dinamicamente a partir do banco externo
    private fun carregarCarrinhoDoBanco() {
        val userId = auth.currentUser?.uid ?: "usuario_anonimo"
        db.collection("carrinho").document(userId)
            .get()
            .addOnSuccessListener { document ->
                if (document != null && document.contains("quantidade")) {
                    quantidadeItensCarrinho = document.getLong("quantidade")?.toInt() ?: 0
                    txtContadorCarrinho.text = quantidadeItensCarrinho.toString()
                }
            }
    }

    // Função que salva a adição de itens no banco de dados externo (Firebase)
    private fun salvarItemNoCarrinhoBanco(nomeProduto: String) {
        quantidadeItensCarrinho++
        txtContadorCarrinho.text = quantidadeItensCarrinho.toString()

        val userId = auth.currentUser?.uid ?: "usuario_anonimo"
        
        // Atualiza a quantidade do carrinho na nuvem para o usuário logado
        val dadosCarrinho = hashMapOf(
            "quantidade" to quantidadeItensCarrinho,
            "ultimoProdutoAdicionado" to nomeProduto
        )

        db.collection("carrinho").document(userId)
            .set(dadosCarrinho)
            .addOnSuccessListener {
                Toast.makeText(this, "Item adicionado ao carrinho com sucesso e salvo na nuvem!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Erro ao salvar na nuvem: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // Função que registra de forma definitiva o pedido final no banco de dados externo
    private fun salvarCompraNoBanco() {
        val userId = auth.currentUser?.uid ?: "usuario_anonimo"
        
        val dadosCompra = hashMapOf(
            "userId" to userId,
            "totalItens" to quantidadeItensCarrinho,
            "status" to "Finalizado com Sucesso",
            "timestamp" to com.google.firebase.Timestamp.now()
        )

        // Adiciona um novo registro na coleção de pedidos/compras externas
        db.collection("compras")
            .add(dadosCompra)
            .addOnSuccessListener { documentReference ->
                Toast.makeText(this, "Compra realizada com sucesso! ID do pedido na nuvem: ${documentReference.id}", Toast.LENGTH_LONG).show()
                
                // Limpa o carrinho no aplicativo e atualiza no banco externo
                quantidadeItensCarrinho = 0
                txtContadorCarrinho.text = "0"
                
                db.collection("carrinho").document(userId)
                    .set(hashMapOf("quantidade" to 0))
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Erro ao registrar compra no banco externo: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun irParaLogin() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }
}