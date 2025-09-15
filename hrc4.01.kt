fun main() {
    val estudantes = mutableListOf<String>()
    var nome: String

    println("Digite os nomes dos estudantes. Para parar, digite 'PARE'.")

    while (true) {
        print("Nome do estudante: ")
        nome = readLine()!!.trim()

        if (nome.equals("PARE", ignoreCase = true)) {
            break
        }

        if (nome.isNotEmpty()) {
            estudantes.add(nome)
        } else {
            println("Nome inválido! Tente novamente.")
        }
    }

    println("\nQuantidade de estudantes cadastrados: ${estudantes.size}")
    println("Lista de estudantes:")

    for ((index, estudante) in estudantes.withIndex()) {
        println("${index + 1}. $estudante")
    }
}