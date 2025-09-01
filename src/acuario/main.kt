package acuario

fun construirAcuario() {
    val acuario = Acuario(largo = 25, ancho = 25, alto = 40)
    acuario.imprimirTamano()
    val torre = TanqueTorre(diametro = 25, alto = 40)
    torre.imprimirTamano()
}

fun main() {
    construirAcuario()
}