fun main() {

    // 🔹 STATEMENT (perintah)
    var a = 20
    var b = 4

    // 🔹 EXPRESSION (menghasilkan nilai)
    var hasil = a % b   // 20 % 4

    println("Hasil modulus = $hasil")

    // 🔹 Contoh lain expression
    var x = 10 + 5
    println("Hasil penjumlahan = $x")

    // 🔹 Statement dalam kontrol (if)
    if (x > 10) {
        println("x lebih besar dari 10")
    }

    // 🔹 Penggunaan while yang BENAR
    var rem = a % b
    while (rem != 0) {
        println("Sisa = $rem")
        rem = a % b
        break
    }

    println("Program selesai")
}