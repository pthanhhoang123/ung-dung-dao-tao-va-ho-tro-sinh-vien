package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class XacNhatOtpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_xac_nhat_otp)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        val userInput = intent.getStringExtra("USER_INPUT") ?: ""
        if (userInput.isNotEmpty()) {
            findViewById<TextView>(R.id.tvOtpDesc)?.text =
                "Mã xác thực OTP gồm 4 chữ số đã được gửi đến: $userInput"
        }

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)

        val etOtpCode = findViewById<TextInputEditText>(R.id.etOtpCode)
        val btnVerifyOtp = findViewById<MaterialButton>(R.id.btnVerifyOtp)

        btnVerifyOtp.setOnClickListener {
            val otp = etOtpCode.text.toString().trim()
            if (otp.length < 4) {
                Toast.makeText(this, "Vui lòng nhập đủ 4 chữ số OTP", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Xác thực mã OTP thành công!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, DatLaiMatKhauActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}
