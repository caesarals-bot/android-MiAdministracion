package com.ideasprojects.cesar_londono_20250803.data.model

data class Visitor(
    val id: Long = 0,
    val rut: String,
    val name: String,
    val lastName: String,
    val buildingId: Long,
    val department: String, // Departamento/casa destino
    val entryDate: String, // Using String for simplicity, can be improved later
    val exitDate: String? = null
)
