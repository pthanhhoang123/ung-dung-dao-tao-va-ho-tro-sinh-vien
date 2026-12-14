package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class TinChiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tin_chi)

        findViewById<View>(R.id.btnBack)?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        findViewById<View>(R.id.cardRegisterCredit)?.setOnClickListener {
            startActivity(Intent(this, DangKyTinChiActivity::class.java))
        }

        findViewById<View>(R.id.cardTuitionStatus)?.setOnClickListener {
            startActivity(Intent(this, TinhTrangHocPhiActivity::class.java))
        }
        findViewById<View>(R.id.btnDanhMuc).setOnClickListener {
            startActivity(Intent(this, LopHocPhanActivity::class.java))
        }
        findViewById<View>(R.id.btnDaDangKy).setOnClickListener {
            startActivity(Intent(this, DaDangKyActivity::class.java))
        }
        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        findViewById<View>(R.id.navHome)?.setOnClickListener {
            val intent = Intent(this, TrangChuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        findViewById<View>(R.id.navSearch)?.setOnClickListener {
            startActivity(Intent(this, TimKiemThongBaoActivity::class.java))
            finish()
        }

        findViewById<View>(R.id.navSchedule)?.setOnClickListener {
            startActivity(Intent(this, LichHocActivity::class.java))
            finish()
        }

        findViewById<View>(R.id.navMessage)?.setOnClickListener {
            startActivity(Intent(this, TinNhanActivity::class.java))
            finish()
        }
    }
}
