package dev.aaa1115910.bv.util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class KLoggerExtendsTest {
    @Test
    fun `toStringSafe returns the string value of the message`() {
        assertEquals("hello", { "hello" }.toStringSafe())
    }

    @Test
    fun `toStringSafe stringifies non string values`() {
        assertEquals("42", { 42 }.toStringSafe())
    }

    @Test
    fun `toStringSafe renders null as the literal null`() {
        assertEquals("null", { null }.toStringSafe())
    }

    @Test
    fun `toStringSafe swallows exceptions from the message lambda`() {
        val message = { throw RuntimeException("boom") }
        val result = message.toStringSafe()
        assertTrue(result.startsWith("Log message invocation failed:"))
        assertTrue(result.contains("boom"))
    }

    @Test
    fun `getErrorLog describes the failure`() {
        val result = ErrorMessageProducer.getErrorLog(IllegalStateException("bad"))
        assertEquals("Log message invocation failed: java.lang.IllegalStateException: bad", result)
    }
}
