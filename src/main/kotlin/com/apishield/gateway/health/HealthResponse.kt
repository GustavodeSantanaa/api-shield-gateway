package com.apishield.gateway.health

data class HealthResponse(
    val status: String,
    val application: String,
    val version: String
)
