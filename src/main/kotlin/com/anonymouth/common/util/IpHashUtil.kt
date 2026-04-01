package com.anonymouth.common.util

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import java.security.MessageDigest

@Component
class IpHashUtil(
    @Value("\${app.security.ip-hash-salt}") private val salt: String,
) {
    fun hash(ip: String): String {
        val input = ip + salt
        val digest = MessageDigest.getInstance("SHA-256")
        return digest.digest(input.toByteArray())
            .joinToString("") { "%02x".format(it) }
    }
}
