package io.github.eugenezzf.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object DateTimeUtils {

    fun formatToLocalDate(dateUtcStr: String?): String {
        if (dateUtcStr.isNullOrEmpty()) return "TBD"
        return try {
            val date = parseUtcDate(dateUtcStr) ?: return dateUtcStr
            val outputFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            outputFormat.timeZone = TimeZone.getDefault()
            outputFormat.format(date)
        } catch (e: Exception) {
            dateUtcStr
        }
    }

    fun formatToLocalTime(dateUtcStr: String?): String {
        if (dateUtcStr.isNullOrEmpty()) return "--:--"
        return try {
            val date = parseUtcDate(dateUtcStr) ?: return "--:--"
            val outputFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
            outputFormat.timeZone = TimeZone.getDefault()
            outputFormat.format(date)
        } catch (e: Exception) {
            "--:--"
        }
    }

    private fun parseUtcDate(dateUtcStr: String): Date? {
        val formats = listOf(
            "yyyy-MM-dd HH:mm:ss'Z'",
            "yyyy-MM-dd'T'HH:mm:ss'Z'",
            "yyyy-MM-dd HH:mm:ss"
        )
        for (pattern in formats) {
            try {
                val inputFormat = SimpleDateFormat(pattern, Locale.US)
                inputFormat.timeZone = TimeZone.getTimeZone("UTC")
                val parsed = inputFormat.parse(dateUtcStr)
                if (parsed != null) return parsed
            } catch (e: Exception) {
            }
        }
        return null
    }
}
