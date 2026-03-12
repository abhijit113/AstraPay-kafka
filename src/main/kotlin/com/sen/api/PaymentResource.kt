package org.example.com.sen.api

import jakarta.ws.rs.Consumes
import jakarta.ws.rs.DELETE
import jakarta.ws.rs.GET
import jakarta.ws.rs.NotFoundException
import jakarta.ws.rs.POST
import jakarta.ws.rs.PUT
import jakarta.ws.rs.Path
import jakarta.ws.rs.PathParam
import jakarta.ws.rs.Produces
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import org.example.com.sen.domain.Payment
import org.example.com.sen.domain.PaymentUpdateRequest
import org.example.com.sen.service.PaymentService
import java.util.UUID

@Path("/payments")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
class PaymentResource(
    private val paymentService: PaymentService
) {

    @POST
    suspend fun create(request: PaymentRequest): Response {
        val payment = paymentService.createPayment(request)
        return Response.status(Response.Status.CREATED).entity(payment).build()
    }

    @GET
    @Path("/{id}")
    suspend fun getById(@PathParam("id") id: UUID): Payment =
        paymentService.getPayment(id)
            ?: throw NotFoundException("Payment $id not found")

    @GET
    suspend fun listRecent(
        @QueryParam("limit") limit: Int?
    ): List<Payment> =
        paymentService.listRecentPayments(limit ?: 50)

    @DELETE
    @Path("/{id}")
    suspend fun delete(@PathParam("id") id: UUID) {
        if (!paymentService.deletePayment(id)) {
            throw NotFoundException("Payment $id not found")
        }
    }

    @PUT
    @Path("/{id}")
    suspend fun update(
        @PathParam("id") id: UUID,
        request: PaymentUpdateRequest
    ): Payment =
        paymentService.updatePayment(id, request)
            ?: throw NotFoundException("Payment $id not found")
}
