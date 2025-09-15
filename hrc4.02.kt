fun main() {
    val planetas = arrayOf("Terra", "Marte", "Plutão", "Vênus", "Júpiter", "Saturno")

    print("Digite o nome de um planeta: ")
    val planetaUsuario = readLine()!!.trim()

    if (planetas.contains(planetaUsuario)) {
        println("O planeta $planetaUsuario está na lista.")
    } else {
        println("O planeta $planetaUsuario NÃO está na lista.")
    }
}
