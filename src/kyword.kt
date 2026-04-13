fun main() {

    // 'as' digunakan untuk casting ( keyword)
    val angka: Any = 10
    val hasil = angka as Int
    println("Hasil casting: $hasil")

    // 'in' digunakan dalam perulangan
    for (i in 1..3) {
        println("Perulangan ke-$i")
    }

    // 'is' digunakan untuk cek tipe data
    if (angka is Int) {
        println("angka adalah Int")
    }
}