package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class ThongTinMonHocActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_thong_tin_mon_hoc)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)

        findViewById<View>(R.id.cardLecturer)?.setOnClickListener {
            startActivity(Intent(this, ThongTinGiangVienActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnViewNotifications)?.setOnClickListener {
            val intent = Intent(this, TimKiemThongBaoActivity::class.java)
            startActivity(intent)
        }
    }
}
