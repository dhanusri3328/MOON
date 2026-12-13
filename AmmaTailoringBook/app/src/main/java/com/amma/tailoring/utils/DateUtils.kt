package com.amma.tailoring.utils

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object DateUtils {
    fun formatDate(timeMillis: Long): String =
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(timeMillis))

    fun monthRange(year: Int, month: Int): Pair<Long, Long> {
        val start = Calendar.getInstance().apply { clear(); set(year, month, 1, 0, 0, 0) }.timeInMillis
        val end = Calendar.getInstance().apply { clear(); set(year, month + 1, 1, 0, 0, 0) }.timeInMillis
        return start to end
    }

    fun todayRange(): Pair<Long, Long> {
        val startCal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
        }
        val endCal = (startCal.clone() as Calendar).apply { add(Calendar.DAY_OF_MONTH, 1) }
        return startCal.timeInMillis to endCal.timeInMillis
    }
}
