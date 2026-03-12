package org.example.com.sen.provider

import jakarta.enterprise.context.ApplicationScoped
import kotlinx.coroutines.delay
import org.example.com.sen.domain.Payment
import kotlin.random.Random

@ApplicationScoped
class ProviderB : PaymentProvider {

    override suspend fun process(payment: Payment): ProviderResult {
        delay(300)

        val success = Random.nextInt(100) < 80

        return if (success) {
            ProviderResult(true, "ProviderB")
        } else {
            ProviderResult(false, "ProviderB", "Random failure")
        }
    }
}
