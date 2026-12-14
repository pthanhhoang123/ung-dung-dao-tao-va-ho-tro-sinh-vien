package com.example.xaydung

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class LichHocActivity : AppCompatActivity() {

    private data class MonHoc(
        val lop: String, val ten: String, val giangVien: String, val phong: String,
        val thu: Int, val tiet: String, val hieuLuc: Int
    )

    // Muốn đổi lịch thì sửa ở đây
    private val lichHoc = listOf(
        MonHoc("126TGMT2001", "Thị giác máy tính", "Phạm Tuấn", "CS2_304", 3, "2-5", 20260817),
        MonHoc("126DAKTPM03", "Đồ Án Kiểm thử phần mềm", "Bộ môn CNTT", "X", 3, "12", 20260817),
        MonHoc("126LTTD02", "Lập trình trên ĐTDĐ", "Đỗ Phú Huy", "A306", 5, "1-2", 20260817),
        MonHoc("126TTCMCNM01", "TTCM Công nghệ mới", "Bộ môn CNTT", "X", 5, "6", 20260817),
        MonHoc("126HKDNCNTT01", "Học kỳ doanh nghiệp CNTT", "Bộ môn CNTT", "X", 5, "12", 20260817),
        MonHoc("126CNXHKH05", "Chủ nghĩa xã hội khoa học", "Vương Phương Hoa", "A101", 7, "1-2", 20260817),
        MonHoc("126TLTTD05", "TH Lập trình trên ĐTDĐ", "Huỳnh Nhật Nam", "PMT 2", 7, "3-4", 20260907)
    )

    private val tabs = listOf(
        R.id.tabDay0, R.id.tabDay1, R.id.tabDay2, R.id.tabDay3,
        R.id.tabDay4, R.id.tabDay5, R.id.tabDay6
    )
    private val tuan: Calendar = Calendar.getInstance()
    private var ngayChon = 0 // 0 = Thứ Hai ... 6 = Chủ Nhật

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lich_hoc)

        // Mở ra ở hôm nay
        ngayChon = (tuan.get(Calendar.DAY_OF_WEEK) + 5) % 7
        tuan.add(Calendar.DAY_OF_MONTH, -ngayChon)

        tabs.forEachIndexed { i, id ->
            findViewById<View>(id).setOnClickListener {
                ngayChon = i
                hienThi()
            }
        }
        findViewById<View>(R.id.btnPrevWeek).setOnClickListener {
            tuan.add(Calendar.DAY_OF_MONTH, -7)
            hienThi()
        }
        findViewById<View>(R.id.btnNextWeek).setOnClickListener {
            tuan.add(Calendar.DAY_OF_MONTH, 7)
            hienThi()
        }
        findViewById<View>(R.id.btnBack).setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        moManHinh(R.id.navSearch, TimKiemThongBaoActivity::class.java)
        moManHinh(R.id.navCredit, TinChiActivity::class.java)
        moManHinh(R.id.navMessage, TinNhanActivity::class.java)
        findViewById<View>(R.id.navHome).setOnClickListener {
            val intent = Intent(this, TrangChuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        hienThi()
    }

    private fun moManHinh(nut: Int, manHinh: Class<*>) {
        findViewById<View>(nut).setOnClickListener {
            startActivity(Intent(this, manHinh))
            finish()
        }
    }

    private fun hienThi() {
        tabs.forEachIndexed { i, id ->
            val tab = findViewById<TextView>(id)
            tab.setTextColor(getColor(if (i == ngayChon) R.color.figma_blue else R.color.figma_text_secondary))
            tab.setTypeface(null, if (i == ngayChon) Typeface.BOLD else Typeface.NORMAL)
        }

        val dinhDang = SimpleDateFormat("dd/MM", Locale.US)
        val cuoiTuan = (tuan.clone() as Calendar).apply { add(Calendar.DAY_OF_MONTH, 6) }
        findViewById<TextView>(R.id.tvWeek).text =
            "${dinhDang.format(tuan.time)} - ${dinhDang.format(cuoiTuan.time)}/${
                cuoiTuan.get(
                    Calendar.YEAR
                )
            }"

        val ngay = (tuan.clone() as Calendar).apply { add(Calendar.DAY_OF_MONTH, ngayChon) }
        val maNgay = SimpleDateFormat("yyyyMMdd", Locale.US).format(ngay.time).toInt()
        val danhSach = lichHoc.filter { it.thu - 2 == ngayChon && maNgay >= it.hieuLuc }

        val tenThu = if (ngayChon == 6) "Chủ Nhật" else "Thứ ${ngayChon + 2}"
        findViewById<TextView>(R.id.tvDayTitle).text = "$tenThu, ${dinhDang.format(ngay.time)}"
        findViewById<TextView>(R.id.tvSubjectCount).text =
            if (danhSach.isEmpty()) "Không có lịch học" else "${danhSach.size} môn học"

        val khung = findViewById<LinearLayout>(R.id.listSchedule)
        khung.removeAllViews()
        for (mon in danhSach) {
            val the = layoutInflater.inflate(R.layout.item_lich_hoc, khung, false)
            the.findViewById<TextView>(R.id.tvSubject).text = mon.ten
            the.findViewById<TextView>(R.id.tvPeriod).text = "Tiết ${mon.tiet}"
            the.findViewById<TextView>(R.id.tvRoom).text = "Phòng ${mon.phong}"
            the.findViewById<TextView>(R.id.tvTeacher).text = "GV: ${mon.giangVien}"
            the.findViewById<TextView>(R.id.tvClassCode).text = "Lớp ${mon.lop}"
            the.setOnClickListener {
                val thu = listOf("Hai", "Ba", "Tư", "Năm", "Sáu", "Bảy")[mon.thu - 2]
                val tiet = the.findViewById<TextView>(R.id.tvPeriod).text
                val intent = Intent(this, ThongTinMonHocActivity::class.java)
                intent.putExtra("lop", mon.lop)
                intent.putExtra("ten", mon.ten)
                intent.putExtra("giangVien", mon.giangVien)
                intent.putExtra("phong", mon.phong)
                intent.putExtra("lich", "Thứ $thu ($tiet)")
                startActivity(intent)
            }
            khung.addView(the)
        }
    }
}