package com.example.mono

data class Transaction(
    val name: String,
    val date: String,
    val amount: String,
    val icon: Int,
    val isIncome: Boolean
)
