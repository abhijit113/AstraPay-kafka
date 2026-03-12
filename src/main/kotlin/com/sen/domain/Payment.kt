package org.example.com.sen.domain

import io.quarkus.hibernate.reactive.panache.kotlin.PanacheEntityBase
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.PrePersist
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "payments")
class Payment : PanacheEntityBase {

    @Id
    var id: UUID? = null

    var amount: Double? = null

    var currency: String? = null

    @Enumerated(EnumType.STRING)
    var status: PaymentStatus? = null

    var provider: String? = null

    var createdAt: Instant? = null

    @PrePersist
    fun prePersist() {
        if (id == null) id = UUID.randomUUID()
        if (createdAt == null) createdAt = Instant.now()
    }
}
