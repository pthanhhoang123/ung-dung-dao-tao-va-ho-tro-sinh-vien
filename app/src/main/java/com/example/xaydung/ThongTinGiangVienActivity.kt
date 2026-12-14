package com.example.xaydung

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ThongTinGiangVienActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_thong_tin_giang_vien)

        // Mở từ màn hình nhắn tin (không gửi tên) thì hiện thầy Huy
        val ten = intent.getStringExtra("giangVien") ?: "Đỗ Phú Huy"
        val laThayHuy = ten == "Đỗ Phú Huy"
        val tenDayDu = if (laThayHuy) "ThS. $ten" else ten
        val khoa = when {
            laThayHuy -> "Khoa Công nghệ số"
            ten.startsWith("Bộ môn") -> ten
            else -> "Chưa cập nhật"
        }
        val vietTat = if (ten.startsWith("Bộ môn")) "BM"
        else ten.split(" ").takeLast(2).joinToString("") { it.take(1) }

        hien(R.id.tvAvatar, vietTat)
        hien(R.id.tvTenGV, tenDayDu)
        hien(R.id.tvKhoaHeader, khoa)
        hien(R.id.tvHoTen, ten)
        hien(R.id.tvKhoa, khoa)
        hien(R.id.tvSoDienThoai, if (laThayHuy) "0905.xxx.xxx" else "Chưa cập nhật")

        findViewById<View>(R.id.btnBack).setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        findViewById<View>(R.id.btnContact).setOnClickListener {
            Toast.makeText(this, "Đang kết nối liên hệ với $tenDayDu", Toast.LENGTH_SHORT).show()
        }
    }

    private fun hien(id: Int, noiDung: String) {
        findViewById<TextView>(id).text = noiDung
    }
}