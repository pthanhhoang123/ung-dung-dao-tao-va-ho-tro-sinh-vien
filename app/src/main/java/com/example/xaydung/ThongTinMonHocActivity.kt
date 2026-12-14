package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ThongTinMonHocActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_thong_tin_mon_hoc)

        val lop = intent.getStringExtra("lop").orEmpty()
        val giangVien = intent.getStringExtra("giangVien").orEmpty()
        val laLTDD = lop == "126LTTD02"

        hien(R.id.tvTenMon, intent.getStringExtra("ten").orEmpty())
        hien(R.id.tvMaLop, "Lớp $lop")
        hien(R.id.tvTinChi, if (laLTDD) "3 Tín chỉ" else "")
        hien(R.id.tvGiangVien, if (laLTDD) "ThS. $giangVien" else giangVien)
        hien(R.id.tvLichHoc, intent.getStringExtra("lich").orEmpty())
        hien(R.id.tvPhong, "Phòng ${intent.getStringExtra("phong").orEmpty()}")
        hien(R.id.tvNhom, if (laLTDD) "Hệ thống quản lý đào tạo" else "Chưa cập nhật")
        hien(R.id.tvTaiLieu, if (laLTDD) "De_cuong_chi_tiet_LTDTDD.pdf" else "Chưa có tài liệu")
        hien(R.id.tvLoaiFile, if (laLTDD) "PDF" else "")

        findViewById<View>(R.id.btnBack).setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Trang hiển thị giảng viên
        findViewById<View>(R.id.cardLecturer).setOnClickListener {
            val trang = Intent(this, ThongTinGiangVienActivity::class.java)
            trang.putExtra("giangVien", giangVien)
            startActivity(trang)
        }
        }

    private fun hien(id: Int, noiDung: String) {
        findViewById<TextView>(id).text = noiDung
    }
}