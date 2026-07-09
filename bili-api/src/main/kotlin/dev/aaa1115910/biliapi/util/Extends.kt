package dev.aaa1115910.biliapi.util

import io.github.oshai.kotlinlogging.KotlinLogging

private val logger = KotlinLogging.logger { }

/**
 * 将 `HH:mm:ss` 或 `mm:ss` 格式的时长字符串转换为秒数
 *
 * 部分稿件可能没有时长，Web 接口返回 `NaN:NaN:NaN`，App 接口返回空字符串，此时返回 0
 */
fun String.convertStringTimeToSeconds(): Int {
    if (this.startsWith("NaN") || this.isBlank()) return 0
    val parts = this.split(":")
    val hours = if (parts.size == 3) parts[0].toInt() else 0
    val minutes = parts[parts.size - 2].toInt()
    val seconds = parts[parts.size - 1].toInt()
    return (hours * 3600) + (minutes * 60) + seconds
}

/**
 * 将播放量、弹幕数等字符串转换为具体数字
 *
 * web 接口获取到的是 “xx万”，而 grpc 接口获取到的是 “xx.x万播放”，解析失败时返回 -1
 */
fun String.convertStringCountToNumberCount(): Int {
    if (this.startsWith("-")) return 0
    runCatching {
        val number = this
            .replace("弹幕", "")
            .replace("观看", "")
            .replace("播放", "")
            .substringBefore("万").toFloat()
        return (if (this.contains("万")) number * 10000 else number).toInt()
    }.onFailure {
        logger.warn { "convert count [$this] failed: ${it.stackTraceToString()}" }
    }
    return -1
}

fun Long.toBv(): String = AvBvConverter.av2bv(this)
fun String.toAv(): Long = AvBvConverter.bv2av(this)
