package com.pmobtugasakhir.growden

data class ChatModel(
    val sender: String,
    val message: String,
    val time: String,
    val isSeller: Boolean = false // Untuk membedakan gelembung chat pembeli dan penjual
)
