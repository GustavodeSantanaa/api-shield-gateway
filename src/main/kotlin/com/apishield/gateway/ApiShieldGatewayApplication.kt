package com.apishield.gateway

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ApiShieldGatewayApplication

fun main(args: Array<String>) {
    runApplication<ApiShieldGatewayApplication>(*args)
}
