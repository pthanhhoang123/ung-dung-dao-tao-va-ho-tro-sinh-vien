package com.example.xaydung

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class KetQuaHocTapActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ket_qua_hoc_tap)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        val studentName = UserSession.getStudentName(this)
        Toast.makeText(this, "Bảng điểm sinh viên: $studentName", Toast.LENGTH_SHORT).show()

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)
    }
}
