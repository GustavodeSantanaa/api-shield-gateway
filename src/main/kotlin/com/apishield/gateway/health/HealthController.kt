package com.apishield.gateway.health

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HealthController (

    private val service: HealthService

){
    @GetMapping("/health")
    fun health() = service.health()
}