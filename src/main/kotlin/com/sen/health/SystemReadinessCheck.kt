package org.example.com.sen.health

import io.vertx.mutiny.pgclient.PgPool
import jakarta.enterprise.context.ApplicationScoped
import org.eclipse.microprofile.health.HealthCheck
import org.eclipse.microprofile.health.HealthCheckResponse
import org.eclipse.microprofile.health.Readiness

@Readiness
@ApplicationScoped
class SystemReadinessCheck(
    private val pgPool: PgPool
) : HealthCheck {

    override fun call(): HealthCheckResponse {
        return try {
            // blocking health check thread is OK here; but avoid long waits
            pgPool.query("SELECT 1").execute().await().indefinitely()
            HealthCheckResponse.up("db")
        } catch (e: Exception) {
            HealthCheckResponse.down("db")
        }
    }
}
