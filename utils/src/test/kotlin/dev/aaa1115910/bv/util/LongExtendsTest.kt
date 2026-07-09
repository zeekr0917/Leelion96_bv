package dev.aaa1115910.bv.util

import kotlin.test.Test
import kotlin.test.assertEquals

class LongExtendsTest {
    @Test
    fun `zero milliseconds formats as 00 colon 00`() {
        assertEquals("00:00", 0L.formatMinSec())
    }

    @Test
    fun `negative milliseconds fall back to 00 colon 00`() {
        assertEquals("00:00", (-1L).formatMinSec())
        assertEquals("00:00", (-60_000L).formatMinSec())
    }

    @Test
    fun `less than one second is truncated to zero`() {
        assertEquals("00:00", 500L.formatMinSec())
        assertEquals("00:00", 999L.formatMinSec())
    }

    @Test
    fun `single seconds are zero padded`() {
        assertEquals("00:01", 1_000L.formatMinSec())
        assertEquals("00:09", 9_000L.formatMinSec())
    }

    @Test
    fun `seconds are truncated not rounded`() {
        assertEquals("00:01", 1_999L.formatMinSec())
    }

    @Test
    fun `boundary between seconds and minutes`() {
        assertEquals("00:59", 59_000L.formatMinSec())
        assertEquals("01:00", 60_000L.formatMinSec())
        assertEquals("01:01", 61_000L.formatMinSec())
    }

    @Test
    fun `several minutes format correctly`() {
        assertEquals("09:59", 599_000L.formatMinSec())
        assertEquals("10:00", 600_000L.formatMinSec())
        assertEquals("59:59", 3_599_000L.formatMinSec())
    }

    @Test
    fun `durations of an hour or more overflow the minutes field`() {
        assertEquals("60:00", 3_600_000L.formatMinSec())
        assertEquals("61:01", 3_661_000L.formatMinSec())
    }
}
