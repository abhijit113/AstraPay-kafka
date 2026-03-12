package org.example.com.sen.repository

import io.quarkus.hibernate.reactive.panache.kotlin.PanacheRepositoryBase
import io.quarkus.panache.common.Page
import io.smallrye.mutiny.Uni
import jakarta.enterprise.context.ApplicationScoped
import org.example.com.sen.domain.Payment
import java.util.UUID

@ApplicationScoped
class PaymentRepository : PanacheRepositoryBase<Payment, UUID> {

    fun findByPaymentId(id: UUID): Uni<Payment?> =
        this.find("id", id).firstResult()

    fun listRecent(limit: Int = 50): Uni<List<Payment>> {
        val safeLimit = limit.coerceIn(1, 200)
        return this.find("order by createdAt desc")
            .page(Page.ofSize(safeLimit))
            .list()
    }

    fun findEntity(id: UUID): Uni<Payment?> =
        this.find("id", id).firstResult()

    fun deleteEntity(payment: Payment): Uni<Boolean> =
        this.delete(payment).replaceWith(true)
}
