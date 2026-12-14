package com.example.xaydung

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TinhTrangHocPhiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tinh_trang_hoc_phi)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        val studentName = UserSession.getStudentName(this)
        Toast.makeText(this, "Học phí sinh viên $studentName: Đã hoàn thành 100%", Toast.LENGTH_SHORT).show()

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)
    }
}
