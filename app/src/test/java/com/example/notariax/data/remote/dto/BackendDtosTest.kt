package com.example.notariax.data.remote.dto

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BackendDtosTest {
    private val gson = Gson()

    @Test
    fun usuarioResponseMapsBackendJson() {
        val user = gson.fromJson(
            """{"rut":"12345678K","nombreCompleto":"Juan Perez","email":"juan@example.invalid"}""",
            UsuarioResponse::class.java
        )

        assertEquals("12345678K", user.rut)
        assertEquals("Juan Perez", user.nombreCompleto)
        assertEquals("juan@example.invalid", user.email)
    }

    @Test
    fun tramiteResponseMapsBackendJson() {
        val tramite = gson.fromJson(
            """{"id":7,"rut":"12345678K","tipoTramite":"Poder","antecedentes":"Sin observaciones","documentoAdjunto":true,"estado":"PENDIENTE","fechaCreacion":"2026-12-14T10:00:00"}""",
            TramiteResponse::class.java
        )

        assertEquals(7L, tramite.id)
        assertEquals("12345678K", tramite.rut)
        assertEquals("PENDIENTE", tramite.estado)
        assertEquals(true, tramite.documentoAdjunto)
    }

    @Test
    fun tramiteResponseWithoutFieldsKeepsNulls() {
        val tramite = gson.fromJson("{}", TramiteResponse::class.java)

        assertNull(tramite.id)
        assertNull(tramite.estado)
    }
}
