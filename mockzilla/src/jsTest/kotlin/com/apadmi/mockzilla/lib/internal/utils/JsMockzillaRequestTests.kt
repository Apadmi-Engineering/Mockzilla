package com.apadmi.mockzilla.lib.internal.utils

import org.w3c.fetch.Request as JsRequest

import kotlin.test.Test
import kotlin.test.assertEquals

class JsMockzillaRequestTests {
    @Test
    fun `uri - url with query - returns path and query`() {
        /* Run Test */
        val request = JsMockzillaRequest(JsRequest("http://localhost:32982/local-mock/a/b?x=1&y=2"))

        /* Verify */
        assertEquals("/local-mock/a/b?x=1&y=2", request.uri)
    }

    @Test
    fun `uri - url without query - returns path only`() {
        /* Run Test */
        val request = JsMockzillaRequest(JsRequest("http://localhost:32982/local-mock/a/b"))

        /* Verify */
        assertEquals("/local-mock/a/b", request.uri)
    }

    @Test
    fun `uri - url with encoded query - keeps the encoding`() {
        /* Run Test */
        val request = JsMockzillaRequest(JsRequest("http://localhost:32982/local-mock/a/b?q=a%20b"))

        /* Verify */
        assertEquals("/local-mock/a/b?q=a%20b", request.uri)
    }
}
