package com.example.xaydung

import android.content.Context

data class LopHP(
    val maHP: String, val tenLHP: String, val tenHP: String, val soTC: Int,
    val thu: Int, val tuTiet: Int, val denTiet: Int, val giangVien: String,
    val sl: Int, val daDK: Int, val ghiChu: String = "",
    val phong: String = "", val ngay: String = ""
)

object DuLieuLopHP {

    private fun theChat(ma: String, lop: String, ten: String, mon: String, daDK: Int = 45) =
        LopHP(ma, lop, ten, 1, 2, 1, 4, "", 45, daDK, mon)

    private fun khac(
        ma: String, lop: String, ten: String, tc: Int, gv: String, thu: Int, tu: Int, den: Int,
        sl: Int, daDK: Int, phong: String = "A", ngay: String = "04/01/2027"
    ) = LopHP(ma, lop, ten, tc, thu, tu, den, gv, sl, daDK, "", phong, ngay)

    private const val TC2 = "Giáo dục thể chất II"
    private const val TC4 = "Giáo dục thể chất IV"
    private const val DMST = "Đổi mới, sáng tạo, khởi nghiệp"

    // Muốn thêm lớp thì thêm một dòng ở đây
    val danhSach = listOf(
        LopHP("5209007", "226CNXHKH01", "Chủ nghĩa xã hội khoa học", 2, 2, 1, 2, "Hoàng Thị Kim Liên", 80, 78),
        theChat("5013002", "226GDTC203", TC2, "Bóng đá"),
        theChat("5013002", "226GDTC204", TC2, "Bóng đá"),
        theChat("5013002", "226GDTC213", TC2, "Thể dục"),
        theChat("5013002", "226GDTC214", TC2, "Thể dục"),
        theChat("5013004", "226GDTC401", TC4, "Bóng chuyền"),
        theChat("5013004", "226GDTC402", TC4, "Bóng chuyền"),
        theChat("5013004", "226GDTC409", TC4, "Pickleball"),
        theChat("5013004", "226GDTC410", TC4, "Pickleball"),
        theChat("5013004", "226GDTC419", TC4, "Võ Vinam", 22),
        theChat("5013004", "226GDTC420", TC4, "Võ Vinam", 8),
        LopHP("5211005", "226PLDC01", "Pháp luật đại cương", 2, 2, 1, 2, "Lê Thị Phương Trang", 90, 82),
        khac("5209005", "226THML02", "Triết học Mác-Lênin", 3, "Lê Hữu Ái", 2, 10, 12, 90, 87, ngay = "15/02/2027"),
        khac("KD5209005", "226THMLK01", "Triết học Mác-Lênin", 3, "Lê Hữu Ái", 4, 7, 9, 80, 80, ngay = "15/02/2027"),
        khac("5506240", "226MYHKT01", "Mỹ học kiến trúc", 2, "Phan Bảo An", 4, 1, 2, 40, 10),
        khac("KD5211005", "226PLDCK03", "Pháp luật đại cương", 2, "Phan Minh Lưu An", 4, 7, 8, 90, 85, ngay = "15/02/2027"),
        khac("KD5211005", "226PLDCK04", "Pháp luật đại cương", 2, "Phan Minh Lưu An", 4, 9, 10, 90, 87, ngay = "15/02/2027"),
        khac("5506244", "226CDNTKT01", "Chuyên đề nội thất", 2, "Lê Thị Kim Anh", 2, 9, 11, 50, 30),
        khac("5506231", "226DAQH01", "Đồ án Quy hoạch", 3, "Lê Thị Kim Anh", 2, 12, 12, 25, 21, "B201"),
        khac("5506223", "226QHDT202", "Quy hoạch đô thị 2", 2, "Lê Thị Kim Anh", 3, 3, 4, 40, 37),
        khac("5502010", "226DMSTKN07", DMST, 2, "Võ Trung Hùng", 3, 1, 2, 70, 70),
        khac("5505325", "226QTDACNTT01", "Quản trị dự án CNTT", 2, "Võ Trung Hùng", 3, 7, 8, 60, 57),
        khac("5505325", "226QTDACNTT02", "Quản trị dự án CNTT", 2, "Võ Trung Hùng", 3, 9, 10, 60, 26),
        khac("5502010", "226DMSTKN08", DMST, 2, "Võ Trung Hùng", 4, 1, 2, 70, 70),
        khac("5502010", "226DMSTKN09", DMST, 2, "Võ Trung Hùng", 4, 7, 8, 70, 70),
        khac("5502010", "226DMSTKN10", DMST, 2, "Võ Trung Hùng", 4, 9, 10, 70, 70),
        khac("5505183", "226NNCNC04", "Ngoại ngữ chuyên ngành CNTT", 2, "Võ Trung Hùng", 5, 3, 5, 40, 11),
        khac("5502010", "226DMSTKN11", DMST, 2, "Võ Trung Hùng", 5, 7, 8, 70, 70)
    )

    fun docDaDangKy(context: Context): Set<String> =
        context.getSharedPreferences("dang_ky", Context.MODE_PRIVATE)
            .getStringSet(UserSession.getStudentId(context), emptySet()).orEmpty().toSet()

    fun luuDaDangKy(context: Context, ds: Set<String>) {
        context.getSharedPreferences("dang_ky", Context.MODE_PRIVATE).edit()
            .putStringSet(UserSession.getStudentId(context), ds).apply()
    }
}