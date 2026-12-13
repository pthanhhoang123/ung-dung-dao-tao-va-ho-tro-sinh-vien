package com.example.xaydung

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class KetQuaHocTapActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ket_qua_hoc_tap)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)
    }
}
