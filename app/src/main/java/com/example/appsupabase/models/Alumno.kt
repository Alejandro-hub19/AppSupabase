package com.example.appsupabase.models

import kotlinx.serialization.Serializable

@Serializable
data class Alumno(
    val id: Long? = null,
    val foto: String? = null,
    val nombres: String,
    val correo: String,
    val paralelo: String,
    val telefono: String? = null
)