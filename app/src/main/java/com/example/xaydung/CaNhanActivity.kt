package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class CaNhanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ca_nhan)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        findViewById<TextView>(R.id.tvProfileName)?.text = UserSession.getStudentName(this)
        findViewById<TextView>(R.id.tvProfileStudentId)?.text = UserSession.getStudentId(this)
        findViewById<TextView>(R.id.tvProfileEmail)?.text = UserSession.getStudentEmail(this)

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)

        findViewById<View>(R.id.cardGradesResult)?.setOnClickListener {
            startActivity(Intent(this, KetQuaHocTapActivity::class.java))
        }

        findViewById<View>(R.id.cardExamSchedule)?.setOnClickListener {
            startActivity(Intent(this, LichThiActivity::class.java))
        }

        findViewById<View>(R.id.cardChangePassword)?.setOnClickListener {
            startActivity(Intent(this, DoiMatKhauActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnLogout)?.setOnClickListener {
            Toast.makeText(this, "Đã đăng xuất khỏi tài khoản", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DangNhapActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        findViewById<View>(R.id.navHome)?.setOnClickListener {
            startActivity(Intent(this, TrangChuActivity::class.java))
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

        findViewById<View>(R.id.navCredit)?.setOnClickListener {
            startActivity(Intent(this, TinChiActivity::class.java))
            finish()
        }

        findViewById<View>(R.id.navMessage)?.setOnClickListener {
            startActivity(Intent(this, TinNhanActivity::class.java))
            finish()
        }
    }
}
