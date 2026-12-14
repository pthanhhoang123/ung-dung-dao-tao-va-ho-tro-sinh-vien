package com.example.xaydung

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TableLayout
import android.widget.TableRow
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

// ===== Màn hình 1: xác nhận bằng mã đăng ký =====
class XacNhanDangKyActivity : AppCompatActivity() {

    private val daChon = mutableListOf<LopHP>()
    private var maDangKy = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val ds = intent.getStringArrayListExtra("dangChon").orEmpty()
        daChon.addAll(DuLieuLopHP.danhSach.filter { it.tenLHP in ds })
        maDangKy = savedInstanceState?.getString("ma")
            ?: (1000000000L..9999999999L).random().toString()

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = quayLai()
        })
        veManHinh()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("ma", maDangKy)
        intent.putStringArrayListExtra("dangChon", ArrayList(daChon.map { it.tenLHP }))
    }

    private fun tongTC() = daChon.sumOf { it.soTC }

    private fun veManHinh() {
        val khung = khungDoc("XÁC NHẬN ĐĂNG KÝ MÔN HỌC") { quayLai() }
        khung.addView(chu("Tổng số tín chỉ đăng ký: ${tongTC()} tín chỉ.", 16f, CHU_DAM))

        val bang = TableLayout(this)
        val rong = listOf(44, 90, 150, 120, 110, 48, 44, 48, 48, 70)
        val tenCot = listOf(
            "STT", "Mã HP", "Tên học phần", "Tên LHP", "Giảng viên",
            "Số TC", "Thứ", "Từ tiết", "Đến tiết", "Thao tác"
        )
        bang.addView(hang(tenCot, rong, XANH, Color.WHITE))
        daChon.forEachIndexed { i, lop ->
            val dong = hang(
                listOf(
                    "${i + 1}", lop.maHP, lop.tenHP, lop.tenLHP, lop.giangVien,
                    "${lop.soTC}", "${lop.thu}", "${lop.tuTiet}", "${lop.denTiet}"
                ), rong, Color.WHITE, CHU_DAM
            )
            val xoa = chu("✕", 18f, Color.RED).apply {
                gravity = android.view.Gravity.CENTER
                background = nenO(Color.WHITE)
                setOnClickListener {
                    daChon.remove(lop)
                    veManHinh()
                }
            }
            themO(dong, xoa, rong[9])
            bang.addView(dong)
        }
        khung.addView(HorizontalScrollView(this).apply { addView(bang) })

        khung.addView(
            chu(
                "Sinh viên cần hoàn thành bước Xác nhận đăng ký môn học để hoàn tất quá trình đăng ký.",
                14f, Color.parseColor("#721C24")
            ).apply {
                setBackgroundColor(Color.parseColor("#F8D7DA"))
                setPadding(dp(12), dp(12), dp(12), dp(12))
            }
        )
        khung.addView(chu("Mã đăng ký: $maDangKy", 18f, Color.parseColor("#0C5460")).apply {
            setTypeface(null, Typeface.BOLD)
            setBackgroundColor(Color.parseColor("#D1ECF1"))
            setPadding(dp(12), dp(20), dp(12), dp(20))
        })

        val oNhap = EditText(this).apply {
            hint = "Nhập mã đăng ký"
            inputType = InputType.TYPE_CLASS_NUMBER
            setTextColor(CHU_DAM)
            setHintTextColor(Color.GRAY)
        }
        khung.addView(oNhap)

        khung.addView(Button(this).apply {
            text = "Xác nhận đăng ký"
            setOnClickListener { xacNhan(oNhap.text.toString().trim()) }
        })
        khung.addView(Button(this).apply {
            text = "Quay lại"
            setOnClickListener { quayLai() }
        })
    }

    private fun xacNhan(maNhap: String) {
        val loi = when {
            tongTC() < 14 -> "Tổng số tín chỉ không đủ. Vui lòng kiểm tra lại"
            maNhap != maDangKy -> "Mã đăng ký không đúng. Vui lòng nhập lại"
            else -> null
        }
        if (loi != null) {
            AlertDialog.Builder(this).setMessage(loi).setPositiveButton("Đóng", null).show()
            return
        }
        DuLieuLopHP.luuDaDangKy(this, daChon.map { it.tenLHP }.toSet())
        getSharedPreferences("ma_dang_ky", MODE_PRIVATE).edit()
            .putString(UserSession.getStudentId(this), maDangKy).apply()
        startActivity(Intent(this, DaDangKyActivity::class.java))
        finish()
    }

    // Trở về màn chọn môn, giữ lại các môn đang chọn
    private fun quayLai() {
        val trang = Intent(this, DangKyTinChiActivity::class.java)
        trang.putStringArrayListExtra("dangChon", ArrayList(daChon.map { it.tenLHP }))
        startActivity(trang)
        finish()
    }
}

// ===== Màn hình 2: danh sách đã đăng ký thành công =====
class DaDangKyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        veManHinh()
    }

    private fun veManHinh() {
        val daLuu = DuLieuLopHP.docDaDangKy(this)
        val ds = DuLieuLopHP.danhSach.filter { it.tenLHP in daLuu }
        val tong = ds.sumOf { it.soTC }
        val ma = getSharedPreferences("ma_dang_ky", MODE_PRIVATE)
            .getString(UserSession.getStudentId(this), null) ?: "(chưa có)"

        val khung = khungDoc("ĐĂNG KÝ HỌC PHẦN") { finish() }
        khung.addView(
            chu(
                "Hiện tại tổng số tín chỉ đã đăng ký là $tong.0. Tổng số tín chỉ tối thiểu cần đăng ký là 14 tín chỉ",
                14f, Color.parseColor("#721C24")
            ).apply {
                setBackgroundColor(Color.parseColor("#F8D7DA"))
                setPadding(dp(12), dp(12), dp(12), dp(12))
            }
        )

        val dongMa = LinearLayout(this).apply { gravity = android.view.Gravity.CENTER_VERTICAL }
        dongMa.addView(chu("Mã đăng ký: $ma   ", 16f, CHU_DAM))
        dongMa.addView(Button(this).apply {
            text = "Copy"
            setOnClickListener {
                getSystemService(android.content.ClipboardManager::class.java)
                    .setPrimaryClip(android.content.ClipData.newPlainText("Mã đăng ký", ma))
                android.widget.Toast.makeText(context, "Đã sao chép", android.widget.Toast.LENGTH_SHORT).show()
            }
        })
        khung.addView(dongMa)

        khung.addView(chu("Danh sách các lớp học phần 226 đã đăng ký", 17f, CHU_DAM).apply {
            setTypeface(null, Typeface.BOLD)
            setPadding(0, dp(8), 0, dp(8))
        })

        val cacO = mutableListOf<Pair<LopHP, android.widget.CheckBox>>()
        val nutHuy = Button(this).apply {
            text = "Hủy đăng ký LHP đã chọn"
            setOnClickListener { hoiHuy(cacO.filter { it.second.isChecked }.map { it.first }) }
        }
        khung.addView(nutHuy)

        val rong = listOf(44, 48, 90, 180, 130, 60, 44, 48, 48, 70)
        val bang = TableLayout(this)

        // Hàng tiêu đề, có ô chọn tất cả
        val dau = TableRow(this)
        themChu(dau, "STT", rong[0], XANH, Color.WHITE)
        val chonHet = android.widget.CheckBox(this).apply {
            buttonTintList = android.content.res.ColorStateList.valueOf(Color.WHITE)
            setOnCheckedChangeListener { _, tich -> cacO.forEach { it.second.isChecked = tich } }
        }
        themO(dau, oChua(chonHet, XANH), rong[1])
        val tenCot = listOf("Mã HP", "Môn học", "Tên LHP", "Số tín chỉ", "Thứ", "Từ tiết", "Đến tiết", "Thao tác")
        tenCot.forEachIndexed { i, ten -> themChu(dau, ten, rong[i + 2], XANH, Color.WHITE) }
        bang.addView(dau)

        ds.forEachIndexed { i, lop ->
            val dong = TableRow(this)
            themChu(dong, "${i + 1}", rong[0], Color.WHITE, CHU_DAM)
            val tich = android.widget.CheckBox(this)
            cacO.add(lop to tich)
            themO(dong, oChua(tich, Color.WHITE), rong[1])
            val noiDung = listOf(
                lop.maHP, lop.tenHP, lop.tenLHP, "${lop.soTC}.0",
                "${lop.thu}", "${lop.tuTiet}", "${lop.denTiet}"
            )
            noiDung.forEachIndexed { j, o -> themChu(dong, o, rong[j + 2], Color.WHITE, CHU_DAM) }
            val xoa = chu("✕", 18f, Color.RED).apply {
                gravity = android.view.Gravity.CENTER
                background = nenO(Color.WHITE)
                setOnClickListener { hoiHuy(listOf(lop)) }
            }
            themO(dong, xoa, rong[9])
            bang.addView(dong)
        }
        khung.addView(android.widget.HorizontalScrollView(this).apply { addView(bang) })
        khung.addView(chu("Tổng số tín chỉ đã đăng ký: $tong.0", 16f, CHU_DAM).apply {
            setPadding(0, dp(12), 0, dp(12))
        })
    }

    private fun oChua(tich: android.widget.CheckBox, mau: Int) =
        android.widget.FrameLayout(this).apply {
            background = nenO(mau)
            addView(tich, android.widget.FrameLayout.LayoutParams(dp(32), dp(40), android.view.Gravity.CENTER))
        }

    private fun hoiHuy(canHuy: List<LopHP>) {
        if (canHuy.isEmpty()) {
            AlertDialog.Builder(this).setMessage("Bạn chưa chọn lớp nào").setPositiveButton("Đóng", null).show()
            return
        }
        val daLuu = DuLieuLopHP.docDaDangKy(this)
        val conLai = daLuu - canHuy.map { it.tenLHP }.toSet()
        val tongConLai = DuLieuLopHP.danhSach.filter { it.tenLHP in conLai }.sumOf { it.soTC }
        val canhBao = if (tongConLai < 14) "\nSau khi huỷ bạn chỉ còn $tongConLai tín chỉ, chưa đủ 14." else ""

        AlertDialog.Builder(this)
            .setTitle("Huỷ đăng ký ${canHuy.size} lớp?")
            .setMessage(canHuy.joinToString("\n") { it.tenHP } + canhBao)
            .setPositiveButton("Huỷ đăng ký") { _, _ ->
                DuLieuLopHP.luuDaDangKy(this, conLai)
                veManHinh()
            }
            .setNegativeButton("Đóng", null)
            .show()
    }
}
// ===== Hàm dùng chung cho 2 màn hình =====
private fun AppCompatActivity.khungDoc(tieuDe: String, quayLai: () -> Unit): LinearLayout {
    val khung = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(8), dp(16), dp(16))
    }
    khung.addView(chu("‹  $tieuDe", 17f, XANH).apply {
        setTypeface(null, Typeface.BOLD)
        setPadding(0, dp(8), 0, dp(16))
        setOnClickListener { quayLai() }
    })
    setContentView(ScrollView(this).apply {
        fitsSystemWindows = true
        setBackgroundColor(Color.WHITE)
        addView(khung)
    })
    return khung
}

private fun AppCompatActivity.hang(cacO: List<String>, rong: List<Int>, nen: Int, mau: Int): TableRow {
    val dong = TableRow(this)
    cacO.forEachIndexed { i, noiDung -> themChu(dong, noiDung, rong[i], nen, mau) }
    return dong
}