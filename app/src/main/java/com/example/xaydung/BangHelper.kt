package com.example.xaydung

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.TableRow
import android.widget.TextView

val XANH = Color.parseColor("#3B82F6")
val CHU_DAM = Color.parseColor("#1F2937")

fun Context.dp(so: Int) = (so * resources.displayMetrics.density).toInt()

fun Context.chu(noiDung: String, co: Float, mau: Int) = TextView(this).apply {
    text = noiDung
    textSize = co
    setTextColor(mau)
}

fun Context.nenO(mau: Int) = GradientDrawable().apply {
    setColor(mau)
    setStroke(dp(1), Color.parseColor("#E5E7EB"))
}

fun Context.themO(hang: TableRow, o: View, rong: Int) {
    hang.addView(o, TableRow.LayoutParams(dp(rong), TableRow.LayoutParams.MATCH_PARENT))
}

fun Context.themChu(hang: TableRow, noiDung: String, rong: Int, nen: Int, mauChu: Int) {
    val o = chu(noiDung, 13f, mauChu).apply {
        gravity = Gravity.CENTER_HORIZONTAL
        setPadding(dp(4), dp(10), dp(4), dp(10))
        background = nenO(nen)
    }
    themO(hang, o, rong)
}