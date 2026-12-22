package com.fliprss.app.data

import java.util.concurrent.TimeUnit
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Test

class FreshRssTokenLoginTest {
    private val token = "rick/" + "a".repeat(40)
    private val prefix = "/api/hassio_ingress/example/api/"

    @Test fun apiRootsPreserveIngressPrefixPortAndEscapedPath() {
        val base = "https://ha.example.test:8443/proxy%20path/api/hassio_ingress/example/api"
        for (suffix in listOf("", "/", "/greader.php", "/greader.php/", "/greader.php/reader/api/0")) {
            assertEquals("$base/greader.php/", FreshRssEndpoint.normalize(base + suffix, false))
        }
        assertEquals("https://example.test/api/greader.php/", FreshRssEndpoint.normalize("https://example.test/api/", false))
    }

    @Test fun tokenIsValidatedReadOnlyWithoutClientLoginAndResolvesAccount() = runBlocking {
        MockWebServer().use { server ->
            for (input in listOf(token, "Auth=$token", "GoogleLogin auth=$token")) {
                server.enqueue(MockResponse().setBody("""{"userName":"rick","userId":"rick"}"""))
                val session = GReaderConnector().loginWithApiKey(server.url(prefix).toString(), input, true)
                assertEquals("rick", session.username)
                assertEquals(token, session.token)
                assertEquals(server.url(prefix + "greader.php/").toString(), session.endpoint)
                assertFalse(session.toString().contains(token))
                val request = server.takeRequest(1, TimeUnit.SECONDS)!!
                assertEquals("GET", request.method)
                assertEquals(prefix + "greader.php/reader/api/0/user-info?output=json", request.path)
                assertEquals("GoogleLogin auth=$token", request.getHeader("Authorization"))
                assertEquals(0L, request.bodySize)
                assertFalse(request.path!!.contains(token))
            }
            assertEquals(3, server.requestCount)
        }
    }

    @Test fun malformedTokensAreRejectedBeforeNetworkAccess() = runBlocking {
        MockWebServer().use { server ->
            for (input in listOf("", "write-token", "routing-token", "Bearer $token", "a/b/" + "a".repeat(40),
                "rick/" + "a".repeat(39), "ri\r\nck/" + "a".repeat(40), "rick/" + "é".repeat(40))) {
                try {
                    GReaderConnector().loginWithApiKey(server.url(prefix).toString(), input, true)
                    fail("Accepted malformed token")
                } catch (failure: FreshRssProblem) {
                    assertFalse(failure.signInRequired)
                }
            }
            assertEquals(0, server.requestCount)
        }
    }

    @Test fun expiredTokensAndWrongIdentityAreRejectedWithoutEchoingSecrets() = runBlocking {
        MockWebServer().use { server ->
            for (response in listOf(
                MockResponse().setResponseCode(401).setBody(token),
                MockResponse().setResponseCode(403).setBody(token),
                MockResponse().setBody("""{"userName":"someone-else"}"""),
                MockResponse().setBody("{}"), MockResponse().setResponseCode(204),
                MockResponse().setBody("<html>Ingress login</html>"),
            )) {
                server.enqueue(response)
                try {
                    GReaderConnector().loginWithApiKey(server.url(prefix).toString(), token, true)
                    fail("Accepted unverified token")
                } catch (failure: FreshRssProblem) {
                    assertFalse(failure.message.orEmpty().contains(token))
                    assertFalse(failure.signInRequired)
                }
            }
        }
    }

    @Test fun redirectsNeverForwardTokenToAnotherHost() = runBlocking {
        MockWebServer().use { destination ->
            MockWebServer().use { server ->
                server.enqueue(MockResponse().setResponseCode(302).setHeader("Location", destination.url("/")))
                try {
                    GReaderConnector().loginWithApiKey(server.url(prefix).toString(), token, true)
                    fail("Followed redirect")
                } catch (failure: FreshRssProblem) {
                    assertTrue(failure.message.orEmpty().contains("redirected"))
                }
                assertNull(destination.takeRequest(200, TimeUnit.MILLISECONDS))
            }
        }
    }
}
