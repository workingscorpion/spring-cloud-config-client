package com.config.client.env.controller

import org.springframework.beans.factory.annotation.Value
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/env")
class EnvController {

    @Value("\${microservice.example.greetings}")
    private lateinit var greetings: String

    @GetMapping
    fun greetings() = greetings
}