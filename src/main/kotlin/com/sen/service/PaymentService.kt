package org.example.com.sen.service

import io.quarkus.hibernate.reactive.panache.Panache
import io.smallrye.mutiny.Uni
import io.smallrye.mutiny.coroutines.awaitSuspending
import jakarta.enterprise.context.ApplicationScoped
import org.example.com.sen.api.PaymentRequest
import org.example.com.sen.domain.Payment
import org.example.com.sen.domain.PaymentStatus
import org.example.com.sen.domain.PaymentUpdateRequest
import org.example.com.sen.repository.PaymentRepository
import java.util.UUID

@ApplicationScoped
class PaymentService(
    private val paymentRepository: PaymentRepository
) {

    suspend fun createPayment(request: PaymentRequest): Payment =
        Panache.withTransaction {
            val payment = Payment().apply {
                amount = request.amount
                currency = request.currency
                status = PaymentStatus.CREATED
            }

            paymentRepository.persist(payment)
                .replaceWith(payment)
        }.awaitSuspending()

    suspend fun getPayment(id: UUID): Payment? =
        Panache.withSession {
            paymentRepository.findByPaymentId(id)
        }.awaitSuspending()

    suspend fun listRecentPayments(limit: Int = 50): List<Payment> {
        val safeLimit = limit.coerceIn(1, 200)
        return Panache.withSession {
            paymentRepository.listRecent(safeLimit)
        }.awaitSuspending()
    }

    suspend fun deletePayment(id: UUID): Boolean =
        Panache.withTransaction<Boolean> {
            paymentRepository.findEntity(id)
                .onItem().transformToUni { payment ->
                    if (payment == null) {
                        Uni.createFrom().item(false)
                    } else {
                        paymentRepository.deleteEntity(payment) // Uni<Boolean>
                    }
                }
        }.awaitSuspending()

    suspend fun updatePayment(id: UUID, req: PaymentUpdateRequest): Payment? =
        Panache.withTransaction {
            paymentRepository.findById(id)
                .onItem().ifNotNull().invoke { p ->
                    req.status
                        ?.trim()
                        ?.uppercase()
                        ?.let { p.status = PaymentStatus.valueOf(it) }

                    req.provider?.trim()?.takeIf { it.isNotBlank() }?.let { p.provider = it }
                }
        }.awaitSuspending()
}
