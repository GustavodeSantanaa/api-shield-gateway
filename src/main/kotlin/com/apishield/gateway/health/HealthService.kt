package com.apishield.gateway.health

import org.springframework.stereotype.Service

@Service
class HealthService {

    fun health(): HealthResponse =
        HealthResponse(
            status = "UP",
            application = "API Shield Gateway",
            version = "0.0.1-SNAPSHOT"
        )
}