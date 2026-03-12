package org.example.com.sen.provider

import org.example.com.sen.domain.Payment

interface PaymentProvider {
    suspend fun process(payment: Payment): ProviderResult
}
