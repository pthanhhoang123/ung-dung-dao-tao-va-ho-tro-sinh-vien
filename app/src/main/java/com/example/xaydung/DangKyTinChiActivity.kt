package com.example.xaydung

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.CheckBox
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class DangKyTinChiActivity : AppCompatActivity() {

    private val toiThieu = 14
    private val daChon = mutableListOf<LopHP>()
    private lateinit var tvTong: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val daLuu = intent.getStringArrayListExtra("dangChon")?.toSet()
            ?: DuLieuLopHP.docDaDangKy(this)

        val goc = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            fitsSystemWindows = true
            setBackgroundColor(Color.WHITE)
        }
        goc.addView(chu("‹  Đăng ký tín chỉ", 18f, CHU_DAM).apply {
            setTypeface(null, Typeface.BOLD)
            setPadding(dp(16), dp(16), dp(16), dp(8))
            setOnClickListener { finish() }
        })
        tvTong = chu("", 14f, XANH).apply { setPadding(dp(16), 0, dp(16), dp(8)) }
        goc.addView(tvTong)

        val cuonNgang = HorizontalScrollView(this).apply { addView(taoBang()) }
        val cuonDoc = ScrollView(this).apply { addView(cuonNgang) }
        goc.addView(cuonDoc, LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))

        val nut = Button(this).apply {
            text = "Đăng ký"
            setOnClickListener { dangKy() }
        }
        goc.addView(nut)

        setContentView(goc)
        capNhatTong()
    }

    private fun taoBang(): TableLayout {
        val tenCot = listOf(
            "Mã HP", "Tên học phần", "Tên lớp HP", "Số TC", "Chọn", "Thứ",
            "Từ tiết", "Đến tiết", "Ghi chú", "Giảng viên", "SL", "Đã ĐK"
        )
        val rong = listOf(90, 130, 120, 48, 56, 44, 48, 48, 80, 110, 44, 48)
        val bang = TableLayout(this)

        val tieuDe = TableRow(this)
        tenCot.forEachIndexed { i, ten -> themChu(tieuDe, ten, rong[i], XANH, Color.WHITE) }
        bang.addView(tieuDe)

        for (lop in DuLieuLopHP.danhSach) {
            val dangChon = lop in daChon
            val hetCho = lop.daDK >= lop.sl && !dangChon
            val nen = if (lop.tenLHP.contains("GDTC")) Color.parseColor("#FBE6B8") else Color.WHITE
            val mau = if (hetCho) Color.parseColor("#DC2626") else CHU_DAM
            val hang = TableRow(this)

            val truoc = listOf(lop.maHP, lop.tenHP, lop.tenLHP, "${lop.soTC}.0")
            truoc.forEachIndexed { i, o -> themChu(hang, o, rong[i], nen, mau) }

            val tich = CheckBox(this).apply {
                isChecked = dangChon
                isEnabled = !hetCho
            }
            tich.setOnCheckedChangeListener { _, duocTich ->
                if (duocTich) chonLop(lop, tich) else daChon.remove(lop)
                capNhatTong()
            }
            val khung = FrameLayout(this).apply {
                background = nenO(nen)
                addView(tich, FrameLayout.LayoutParams(dp(32), dp(40), Gravity.CENTER_HORIZONTAL))
            }
            themO(hang, khung, rong[4])

            val sau = listOf(
                "${lop.thu}", "${lop.tuTiet}", "${lop.denTiet}", lop.ghiChu,
                lop.giangVien, "${lop.sl}", "${lop.daDK}"
            )
            sau.forEachIndexed { i, o -> themChu(hang, o, rong[i + 5], nen, mau) }
            bang.addView(hang)
        }
        return bang
    }

    private fun chonLop(lop: LopHP, tich: CheckBox) {
        val trungMon = daChon.any { it.maHP == lop.maHP }
        val trungGio = daChon.any {
            it.thu == lop.thu && it.tuTiet <= lop.denTiet && lop.tuTiet <= it.denTiet
        }
        when {
            trungMon -> {
                tich.isChecked = false
                thongBao("Môn này bạn đã chọn rồi. Vui lòng kiểm tra lại")
            }
            trungGio -> {
                tich.isChecked = false
                thongBao("Thời gian học bị trùng. Vui lòng chọn lại")
            }
            else -> daChon.add(lop)
        }
    }

    private fun capNhatTong() {
        tvTong.text = "Đã chọn: ${daChon.sumOf { it.soTC }} tín chỉ (tối thiểu $toiThieu)"
    }

    private fun dangKy() {
        if (daChon.sumOf { it.soTC } < toiThieu) {
            thongBao("Tổng số tín chỉ không đủ. Vui lòng kiểm tra lại")
            return
        }
        val trang = Intent(this, XacNhanDangKyActivity::class.java)
        trang.putStringArrayListExtra("dangChon", ArrayList(daChon.map { it.tenLHP }))
        startActivity(trang)
        finish()
    }

    private fun thongBao(noiDung: String) {
        AlertDialog.Builder(this)
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }
}