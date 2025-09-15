fun main() {
    val frutas = mutableListOf("maçã", "banana", "laranja", "uva", "manga")

    println("Lista de frutas disponível:")
    println(frutas.joinToString(", "))

    while (frutas.isNotEmpty()) {
        print("Digite o nome de uma fruta para remover: ")
        val fruta = readLine()!!.trim()

        if (frutas.contains(fruta)) {
            frutas.remove(fruta)
            println("Fruta foi retirada da lista.")
        } else {
            println("Fruta indisponível no nosso mercado.")
        }

        if (frutas.isNotEmpty()) {
            println("Frutas restantes: ${frutas.joinToString(", ")}")
        }
    }

    println("Lista de compras finalizada.")
}
