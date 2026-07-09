package dev.aaa1115910.biliapi.util

import kotlin.test.Test
import kotlin.test.assertEquals

internal class ExtendsTest {

    @Test
    fun `convert hh mm ss time string to seconds`() {
        assertEquals(3661, "01:01:01".convertStringTimeToSeconds())
        assertEquals(7325, "02:02:05".convertStringTimeToSeconds())
    }

    @Test
    fun `convert mm ss time string to seconds`() {
        assertEquals(330, "05:30".convertStringTimeToSeconds())
        assertEquals(0, "00:00".convertStringTimeToSeconds())
    }

    @Test
    fun `convert blank or NaN time string to zero`() {
        assertEquals(0, "".convertStringTimeToSeconds())
        assertEquals(0, "   ".convertStringTimeToSeconds())
        assertEquals(0, "NaN:NaN:NaN".convertStringTimeToSeconds())
    }

    @Test
    fun `convert plain count string to number`() {
        assertEquals(1234, "1234".convertStringCountToNumberCount())
        assertEquals(0, "0".convertStringCountToNumberCount())
    }

    @Test
    fun `convert wan suffixed count string to number`() {
        assertEquals(120000, "12万".convertStringCountToNumberCount())
        assertEquals(123000, "12.3万".convertStringCountToNumberCount())
    }

    @Test
    fun `convert count string with trailing words to number`() {
        assertEquals(123000, "12.3万播放".convertStringCountToNumberCount())
        assertEquals(50000, "5万弹幕".convertStringCountToNumberCount())
        assertEquals(80000, "8万观看".convertStringCountToNumberCount())
    }

    @Test
    fun `negative count string returns zero`() {
        assertEquals(0, "-".convertStringCountToNumberCount())
    }

    @Test
    fun `unparsable count string returns minus one`() {
        assertEquals(-1, "abc".convertStringCountToNumberCount())
    }
}
