package org.example.com.sen.provider

import jakarta.enterprise.context.ApplicationScoped
import kotlinx.coroutines.delay
import org.example.com.sen.domain.Payment
import kotlin.random.Random

@ApplicationScoped
class ProviderA : PaymentProvider {

    override suspend fun process(payment: Payment): ProviderResult {
        delay(200) // simulate network latency

        val success = Random.nextInt(100) < 90

        return if (success) {
            ProviderResult(true, "ProviderA")
        } else {
            ProviderResult(false, "ProviderA", "Random failure")
        }
    }
}
