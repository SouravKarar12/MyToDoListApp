package com.example.todolist.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateUtils {

            fun formatDate(timestamp: Long): String {
                        val sdf = SimpleDateFormat("dd/MM/yyyy, hh:mm a", Locale.getDefault())
                        return sdf.format(Date(timestamp))
            }
}
