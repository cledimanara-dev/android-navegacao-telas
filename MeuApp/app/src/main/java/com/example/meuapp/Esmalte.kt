package com.example.meuapp

data class Esmalte(
    val id: Int,
    val nome: String,
    val imagemRes: Int,
    val selecionado: Boolean = true
)