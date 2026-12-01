package com.example.a126lttd01_act85_2415053122222

fun String.chuanHoaTen_2222(): String = trim()

fun String.vietTatTen_2222(): String =
    trim().split(Regex("\\s+"))
        .filter { it.isNotEmpty()}
        .joinToString("") { it.first().uppercase()}

object QuyTacDon_2222 {
    fun taoMaDon_2222(soThuTu: Int): String ="D$soThuTu"
    fun phanLoai_2222(soLuong: Int): String =
        when (soLuong) {
            in 1..3 ->"Don nho"
            in 4..6 -> "don vua"
            in 7..9 -> "don lon"
            else -> "k hop le"
        }
}