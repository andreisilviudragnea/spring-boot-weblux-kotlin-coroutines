package com.example.demo.controller

class Exception1(
    message: String,
    cause: Throwable,
) : RuntimeException(message, cause)
