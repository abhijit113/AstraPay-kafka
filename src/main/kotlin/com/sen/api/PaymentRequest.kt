package org.example.com.sen.api

data class PaymentRequest(
    val amount: Double = 0.0,
    val currency: String = ""
)
