package cr.ac.utn.nutristatus.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateFormatterUtil {
    fun formatToDisplayDate(date: Date): String {
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.US)
        return formatter.format(date)
    }

    fun formatToDisplayDateTime(date: Date): String {
        val formatter = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.US)
        return formatter.format(date)
    }

    fun formatToDisplayTime(date: Date): String {
        val formatter = SimpleDateFormat("hh:mm a", Locale.US)
        return formatter.format(date)
    }

    fun parseDate(dateStr: String): Date {
        return try {
            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.US)
            formatter.parse(dateStr) ?: Date()
        } catch (e: Exception) {
            Date()
        }
    }

    fun parseDateTime(dateStr: String, timeStr: String): Date {
        return try {
            val formatter = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.US)
            formatter.parse("$dateStr $timeStr") ?: parseDate(dateStr)
        } catch (e: Exception) {
            try {
                val formatter2 = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.US)
                formatter2.parse("$dateStr $timeStr") ?: parseDate(dateStr)
            } catch (e2: Exception) {
                parseDate(dateStr)
            }
        }
    }
}
