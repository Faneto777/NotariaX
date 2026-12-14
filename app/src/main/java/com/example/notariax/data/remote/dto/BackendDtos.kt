package com.example.notariax.data.remote.dto

data class UsuarioRequest(
    val rut: String,
    val nombreCompleto: String,
    val email: String,
    val password: String?
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class RecuperarClaveRequest(
    val email: String
)

data class UsuarioResponse(
    val rut: String = "",
    val nombreCompleto: String = "",
    val email: String = ""
)

data class TramiteRequest(
    val rut: String,
    val tipoTramite: String,
    val antecedentes: String,
    val documentoAdjunto: Boolean
)

data class TramiteResponse(
    val id: Long? = null,
    val rut: String? = null,
    val tipoTramite: String? = null,
    val antecedentes: String? = null,
    val documentoAdjunto: Boolean? = null,
    val estado: String? = null,
    val fechaCreacion: String? = null
)

data class FirmaRequest(
    val tramiteId: Long,
    val tokenPin: String
)

data class FirmaResponse(
    val id: Long? = null,
    val tramiteId: Long? = null,
    val firmado: Boolean? = null,
    val fechaFirma: String? = null
)
