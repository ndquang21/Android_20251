//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class PhanSo(var tu: Int, var mau: Int) {

    // Nhập phân số từ bàn phím
    fun nhap() {
        while (true) {
            print("Nhập tử số: ")
            tu = readln().toInt()
            print("Nhập mẫu số: ")
            mau = readln().toInt()
            if (mau != 0) break
            println("Mẫu số phải khác 0, vui lòng nhập lại!")
        }
    }

    // In phân số
    fun xuat() {
        println("$tu/$mau")
    }

    // Tối giản phân số
    fun toiGian() {
        val gcd = gcd(tu, mau)
        tu /= gcd
        mau /= gcd
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    // So sánh phân số
    fun soSanh(ps: PhanSo): Int {
        val left = tu * ps.mau
        val right = ps.tu * mau
        return when {
            left < right -> -1
            left > right -> 1
            else -> 0
        }
    }

    // Cộng phân số
    fun cong(ps: PhanSo): PhanSo {
        val tuMoi = tu * ps.mau + ps.tu * mau
        val mauMoi = mau * ps.mau
        val kq = PhanSo(tuMoi, mauMoi)
        kq.toiGian()
        return kq
    }

    companion object {
        fun gcd(a: Int, b: Int): Int {
            return if (b == 0) kotlin.math.abs(a) else gcd(b, a % b)
        }
    }
}

fun main() {
    print("Nhập số lượng phân số: ")
    val n = readln().toInt()
    val arr = Array(n) { PhanSo(0, 1) }

    // Nhập mảng
    for (i in 0 until n) {
        println("Nhập phân số thứ ${i + 1}:")
        arr[i].nhap()
    }

    // In mảng
    println("Mảng phân số vừa nhập:")
    for (ps in arr) ps.xuat()

    // Tối giản và in
    println("Mảng phân số sau khi tối giản:")
    for (ps in arr) {
        ps.toiGian()
        ps.xuat()
    }

    // Tính tổng
    var tong = PhanSo(0, 1)
    for (ps in arr) tong = tong.cong(ps)
    println("Tổng các phân số:")
    tong.xuat()

    // Tìm phân số lớn nhất
    var maxPs = arr[0]
    for (ps in arr) {
        if (ps.soSanh(maxPs) > 0) maxPs = ps
    }
    print("Phân số lớn nhất: ")
    maxPs.xuat()

    // Sắp xếp giảm dần
    arr.sortWith { a, b -> b.soSanh(a) }
    println("Mảng sau khi sắp xếp giảm dần:")
    for (ps in arr) ps.xuat()
}
