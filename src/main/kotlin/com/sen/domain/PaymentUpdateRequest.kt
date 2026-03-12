package org.example.com.sen.domain

data class PaymentUpdateRequest(
    val status: String? = null,
    val provider: String? = null
)
