package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class DangKyTinChiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dang_ky_tin_chi)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)

        val btnConfirm = findViewById<MaterialButton>(R.id.btnConfirmRegistration)
        btnConfirm?.setOnClickListener {
            val studentName = UserSession.getStudentName(this)
            Toast.makeText(this, "Đã gửi đăng ký tín chỉ cho sinh viên $studentName!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, KetQuaDangKyActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
