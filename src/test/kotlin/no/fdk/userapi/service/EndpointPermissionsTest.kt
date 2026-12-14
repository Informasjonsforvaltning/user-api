package no.fdk.userapi.service

import no.fdk.userapi.configuration.SecurityProperties
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.springframework.mock.http.server.reactive.MockServerHttpRequest
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@Tag("unit")
class EndpointPermissionsTest {
    private val endpointPermissions = EndpointPermissions(SecurityProperties(ssoApiKey = "sso-key", userApiKey = "user-key"))

    @Test
    fun acceptsMatchingKey() {
        assertTrue(endpointPermissions.isFromFDKCluster(MockServerHttpRequest.get("/").header("X-API-KEY", "sso-key").build()))
    }

    @Test
    fun rejectsWrongKey() {
        assertFalse(endpointPermissions.isFromFDKCluster(MockServerHttpRequest.get("/").header("X-API-KEY", "sso-ke").build()))
        assertFalse(endpointPermissions.isFromFDKCluster(MockServerHttpRequest.get("/").header("X-API-KEY", "user-key").build()))
    }

    @Test
    fun rejectsMissingKey() {
        assertFalse(endpointPermissions.isFromFDKCluster(MockServerHttpRequest.get("/").build()))
    }
}
