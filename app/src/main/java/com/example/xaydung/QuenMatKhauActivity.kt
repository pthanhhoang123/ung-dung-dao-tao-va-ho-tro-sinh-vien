package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class QuenMatKhauActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quen_mat_khau)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)

        val etInput = findViewById<TextInputEditText>(R.id.etInput)
        val btnSendOtp = findViewById<MaterialButton>(R.id.btnSendOtp)

        btnSendOtp.setOnClickListener {
            val input = etInput.text.toString().trim()
            if (input.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập mã số sinh viên hoặc Email", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Đã gửi mã xác thực OTP!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, XacNhatOtpActivity::class.java)
                intent.putExtra("USER_INPUT", input)
                startActivity(intent)
            }
        }
    }
}
