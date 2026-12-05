package com.codequest.app

data class Question(
    val id: Int,
    val category: String,
    val text: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)
