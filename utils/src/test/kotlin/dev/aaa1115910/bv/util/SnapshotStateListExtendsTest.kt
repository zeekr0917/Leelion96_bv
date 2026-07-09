package dev.aaa1115910.bv.util

import androidx.compose.runtime.mutableStateListOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SnapshotStateListExtendsTest {
    @Test
    fun `swapList replaces existing content`() {
        val list = mutableStateListOf(1, 2, 3)
        list.swapList(listOf(4, 5))
        assertEquals(listOf(4, 5), list.toList())
    }

    @Test
    fun `swapList clears when given an empty list`() {
        val list = mutableStateListOf("a", "b")
        list.swapList(emptyList())
        assertTrue(list.isEmpty())
    }

    @Test
    fun `swapList populates an initially empty list`() {
        val list = mutableStateListOf<String>()
        list.swapList(listOf("x", "y", "z"))
        assertEquals(listOf("x", "y", "z"), list.toList())
    }

    @Test
    fun `swapList preserves the order of the new list`() {
        val list = mutableStateListOf(0)
        list.swapList(listOf(3, 1, 2))
        assertEquals(listOf(3, 1, 2), list.toList())
    }

    @Test
    fun `swapList copies elements without keeping the source reference`() {
        val list = mutableStateListOf<Int>()
        val source = mutableListOf(1, 2)
        list.swapList(source)
        source.add(3)
        assertEquals(listOf(1, 2), list.toList())
    }
}
