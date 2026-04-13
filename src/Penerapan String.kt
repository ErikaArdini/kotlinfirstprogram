fun main(args: Array<String>) {

    // string yang akan dianalisis
    var s = "A programmer gets stuck in the shower because the instructions on the shampoo were: Lather, Wash, and Repeat."

    println(s)

    // ubah ke huruf kecil
    s = s.lowercase()

    // inisialisasi counter
    var vowelCount = 0
    var consonantCount = 0

    // kelompok huruf
    val vowels = "aeiouy"
    val consonants = "bcdfghjklmnpqrstvwxz"

    // loop utama
    for (c in s) {
        if (vowels.contains(c)) {
            vowelCount++
        } else if (consonants.contains(c)) {
            consonantCount++
        }
    }

    println("Vowels: $vowelCount")
    println("Consonants: $consonantCount")
    println("Other characters: ${s.length - (vowelCount + consonantCount)}")
}