package org.example.com.sen.service

import jakarta.enterprise.context.ApplicationScoped
import org.example.com.sen.domain.Payment
import org.example.com.sen.domain.PaymentStatus
import org.example.com.sen.provider.ProviderA
import org.example.com.sen.provider.ProviderB

@ApplicationScoped
class RoutingService(
    private val providerA: ProviderA,
    private val providerB: ProviderB
) {

    suspend fun route(payment: Payment): Payment {
        val selectedProvider =
            if (payment.amount!! < 1000) providerA else providerB

        val result = selectedProvider.process(payment)

        payment.provider = result.providerName

        payment.status =
            if (result.success) {
                PaymentStatus.SUCCESS
            } else {
                PaymentStatus.FAILED
            }

        return payment
    }
}
