package com.example.xaydung

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TableLayout
import android.widget.TableRow
import androidx.appcompat.app.AppCompatActivity

// Danh mục lớp học phần và Tín chỉ đã đăng ký (chỉ để xem)
class LopHocPhanActivity : AppCompatActivity() {

    override fun onResume() {
        super.onResume()
        val chiXemDaDangKy = intent.getBooleanExtra("daDangKy", false)
        val daLuu = DuLieuLopHP.docDaDangKy(this)
        val danhSach = if (chiXemDaDangKy) {
            DuLieuLopHP.danhSach.filter { it.tenLHP in daLuu }
        } else {
            DuLieuLopHP.danhSach
        }

        val goc = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            fitsSystemWindows = true
            setBackgroundColor(Color.WHITE)
        }
        val tieuDe = if (chiXemDaDangKy) "Tín chỉ đã đăng ký" else "Danh mục lớp học phần"
        goc.addView(chu("‹  $tieuDe", 18f, CHU_DAM).apply {
            setTypeface(null, Typeface.BOLD)
            setPadding(dp(16), dp(16), dp(16), dp(8))
            setOnClickListener { finish() }
        })
        val moTa = if (chiXemDaDangKy) {
            "Tổng: ${danhSach.sumOf { it.soTC }} tín chỉ (${danhSach.size} lớp)"
        } else {
            "Vuốt ngang để xem thêm cột"
        }
        goc.addView(chu(moTa, 13f, Color.GRAY).apply { setPadding(dp(16), 0, dp(16), dp(8)) })

        val tenCot = listOf(
            "STT", "Mã HP", "Tên LHP", "Tên Học Phần", "Số TC", "Giảng Viên", "Thứ",
            "Từ Tiết", "Đến Tiết", "Phòng", "SLĐK", "Đã ĐK", "Cấp", "Ngày hiệu lực", "Ghi chú"
        )
        val rong = listOf(48, 100, 120, 130, 48, 100, 56, 48, 48, 70, 52, 52, 46, 104, 90)
        val bang = TableLayout(this)
        val dau = TableRow(this)
        tenCot.forEachIndexed { i, ten -> themChu(dau, ten, rong[i], XANH, Color.WHITE) }
        bang.addView(dau)

        danhSach.forEachIndexed { stt, lop ->
            val o = listOf(
                "${stt + 1}", lop.maHP, lop.tenLHP, lop.tenHP, "${lop.soTC}.0", lop.giangVien,
                "Thứ ${lop.thu}", "${lop.tuTiet}", "${lop.denTiet}", lop.phong, "${lop.sl}",
                "${lop.daDK}", "DH", lop.ngay, lop.ghiChu
            )
            val hang = TableRow(this)
            o.forEachIndexed { i, noiDung -> themChu(hang, noiDung, rong[i], Color.WHITE, CHU_DAM) }
            bang.addView(hang)
        }

        val cuonNgang = HorizontalScrollView(this).apply { addView(bang) }
        goc.addView(ScrollView(this).apply { addView(cuonNgang) })
        setContentView(goc)
    }
}