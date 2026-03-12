package org.example.com.sen.provider

data class ProviderResult(
    val success: Boolean,
    val providerName: String,
    val errorMessage: String? = null
)
