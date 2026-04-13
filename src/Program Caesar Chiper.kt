fun main(args: Array<String>) {
    // The Caesar cipher

    val s = "blackholesarewheregoddividedbyzero"
    println("Original message: $s")

    var message = ""
    val shift = 1

    // loop tiap karakter
    for (c in s) {
        var i = c.code
        i += shift

        if (i > 'z'.code) {
            i -= 26
        }

        val char = i.toChar()
        message += char
    }

    println("Encrypted message: $message")
}