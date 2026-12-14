package no.fdk.userapi.service

import no.fdk.userapi.configuration.SecurityProperties
import org.springframework.http.server.reactive.ServerHttpRequest
import org.springframework.stereotype.Component
import java.security.MessageDigest

@Component
class EndpointPermissions(private val securityProperties: SecurityProperties) {

    fun isFromFDKCluster(httpRequest: ServerHttpRequest): Boolean {
        val apiKey = httpRequest.headers.getFirst("X-API-KEY") ?: return false
        return MessageDigest.isEqual(apiKey.toByteArray(), securityProperties.ssoApiKey.toByteArray())
    }
}
