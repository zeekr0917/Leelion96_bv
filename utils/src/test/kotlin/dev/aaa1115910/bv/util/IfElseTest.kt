package dev.aaa1115910.bv.util

import androidx.compose.ui.Modifier
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class IfElseTest {
    private data class Marker(val id: String) : Modifier.Element

    private fun Modifier.hasMarker(id: String): Boolean =
        any { it is Marker && it.id == id }

    @Test
    fun `boolean overload applies the true modifier when condition is true`() {
        val result = Modifier.ifElse(true, Marker("yes"), Marker("no"))
        assertTrue(result.hasMarker("yes"))
        assertFalse(result.hasMarker("no"))
    }

    @Test
    fun `boolean overload applies the false modifier when condition is false`() {
        val result = Modifier.ifElse(false, Marker("yes"), Marker("no"))
        assertTrue(result.hasMarker("no"))
        assertFalse(result.hasMarker("yes"))
    }

    @Test
    fun `boolean overload defaults to no extra modifier when condition is false`() {
        val result = Modifier.ifElse(false, Marker("yes"))
        assertFalse(result.hasMarker("yes"))
    }

    @Test
    fun `lambda overload evaluates the condition`() {
        val whenTrue = Modifier.ifElse(condition = { true }, Marker("yes"), Marker("no"))
        assertTrue(whenTrue.hasMarker("yes"))
        assertFalse(whenTrue.hasMarker("no"))

        val whenFalse = Modifier.ifElse(condition = { false }, Marker("yes"), Marker("no"))
        assertTrue(whenFalse.hasMarker("no"))
        assertFalse(whenFalse.hasMarker("yes"))
    }

    @Test
    fun `chaining preserves the receiver modifier`() {
        val result = Modifier.then(Marker("base")).ifElse(true, Marker("extra"))
        assertTrue(result.hasMarker("base"))
        assertTrue(result.hasMarker("extra"))
    }
}
