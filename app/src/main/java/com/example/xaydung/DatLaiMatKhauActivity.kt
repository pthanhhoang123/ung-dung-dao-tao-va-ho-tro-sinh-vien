package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class DatLaiMatKhauActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dat_lai_mat_khau)

        applyTopInsetPadding(findViewById(R.id.headerToolbar))

        val backClick = View.OnClickListener { finish() }
        findViewById<View>(R.id.btnBackContainer)?.setOnClickListener(backClick)
        findViewById<View>(R.id.btnBack)?.setOnClickListener(backClick)

        val etNewPass = findViewById<TextInputEditText>(R.id.etNewPassword)
        val etConfirmPass = findViewById<TextInputEditText>(R.id.etConfirmPassword)
        val btnReset = findViewById<MaterialButton>(R.id.btnResetPassword)

        btnReset.setOnClickListener {
            val newP = etNewPass.text.toString().trim()
            val confirmP = etConfirmPass.text.toString().trim()

            if (newP.isEmpty() || confirmP.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập mật khẩu mới", Toast.LENGTH_SHORT).show()
            } else if (newP != confirmP) {
                Toast.makeText(this, "Mật khẩu xác nhận không trùng khớp", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Đặt lại mật khẩu thành công! Vui lòng đăng nhập lại", Toast.LENGTH_LONG).show()
                val intent = Intent(this, DangNhapActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(intent)
                finish()
            }
        }
    }
}
