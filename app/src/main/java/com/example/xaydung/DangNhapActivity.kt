package com.example.xaydung

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

/**
 * DangNhapActivity - Màn hình đăng nhập hệ thống đào tạo
 * Author: Phan Thanh Hoang (pthanhhoang123)
 */
class DangNhapActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val phien = getSharedPreferences("user_session", MODE_PRIVATE)
        if (phien.contains("token")) {
            startActivity(Intent(this, TrangChuActivity::class.java))
            finish()
            return
        }
        setContentView(R.layout.activity_dang_nhap)

        val etStudentId = findViewById<TextInputEditText>(R.id.etStudentId)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)

        btnLogin.setOnClickListener {
            val studentId = etStudentId.text.toString().trim()
            val password = etPassword.text.toString()

            if (studentId.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ mã số sinh viên và mật khẩu", Toast.LENGTH_SHORT).show()
            } else {
                btnLogin.isEnabled = false
                lifecycleScope.launch {
                    try {
                        val res = ApiClient.auth.login(LoginRequest(studentId, password))
                        UserSession.saveLogin(this@DangNhapActivity, studentId, res.studentName, res.token)
                        Toast.makeText(this@DangNhapActivity, "Xin chào ${res.studentName}!", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@DangNhapActivity, TrangChuActivity::class.java))
                        finish()
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: HttpException) {
                        val msg = if (e.code() == 401) "Sai mã sinh viên hoặc mật khẩu" else "Lỗi máy chủ"
                        Toast.makeText(this@DangNhapActivity, msg, Toast.LENGTH_SHORT).show()
                    } catch (e: IOException) {
                        Toast.makeText(this@DangNhapActivity, "Không kết nối được máy chủ", Toast.LENGTH_SHORT).show()
                    } finally {
                        btnLogin.isEnabled = true
                    }
                }
            }
        }

        tvForgotPassword.setOnClickListener {
            startActivity(Intent(this, QuenMatKhauActivity::class.java))
        }
    }
}
