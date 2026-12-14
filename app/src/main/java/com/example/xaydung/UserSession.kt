package com.example.xaydung

import android.content.Context
import android.content.SharedPreferences

object UserSession {
    private const val PREF_NAME = "user_session"
    private const val KEY_STUDENT_ID = "student_id"
    private const val KEY_STUDENT_NAME = "student_name"
    private const val KEY_STUDENT_EMAIL = "student_email"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveUser(context: Context, input: String) {
        val trimmed = input.trim()
        val (studentId, studentName, email) = when {
            trimmed.equals("tam090305@gmail.com", ignoreCase = true) || trimmed == "23115141122117" -> {
                Triple("23115141122117", "NGUYỄN THANH TÂM", "tam090305@gmail.com")
            }
            trimmed == "23115141122105" -> {
                Triple("23115141122105", "PHAN THANH HOÀNG", "hoang.pt.23115141122105@xaydung.edu.vn")
            }
            else -> {
                val id = if (trimmed.isNotEmpty()) trimmed else "23115141122117"
                val name = if (trimmed.contains("@")) "NGUYỄN THANH TÂM" else "NGUYỄN THANH TÂM"
                val em = if (trimmed.contains("@")) trimmed else "tam090305@gmail.com"
                Triple(id, name, em)
            }
        }

        getPrefs(context).edit().apply {
            putString(KEY_STUDENT_ID, studentId)
            putString(KEY_STUDENT_NAME, studentName)
            putString(KEY_STUDENT_EMAIL, email)
            apply()
        }
    }

    fun saveLogin(context: Context, studentId: String, name: String, token: String) {
        saveUser(context, studentId)
        getPrefs(context).edit().apply {
            putString("token", token)
            apply()
        }
    }

    fun getStudentId(context: Context): String {
        return getPrefs(context).getString(KEY_STUDENT_ID, "23115141122117") ?: "23115141122117"
    }

    fun getStudentName(context: Context): String {
        return getPrefs(context).getString(KEY_STUDENT_NAME, "NGUYỄN THANH TÂM") ?: "NGUYỄN THANH TÂM"
    }

    fun getStudentEmail(context: Context): String {
        return getPrefs(context).getString(KEY_STUDENT_EMAIL, "tam090305@gmail.com") ?: "tam090305@gmail.com"
    }
}
