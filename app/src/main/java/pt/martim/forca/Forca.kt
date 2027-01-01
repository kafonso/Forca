package pt.martim.forca

import java.text.Normalizer
import kotlin.random.Random

/** A letra sem acento nem cedilha, em maiúscula: 'ã' -> 'A', 'ç' -> 'C'. */
fun base(c: Char): Char = Normalizer.normalize(c.toString(), Normalizer.Form.NFD)[0].uppercaseChar()

/** Regras: adivinhar a palavra letra a letra com menos de 7 erros. */
class Forca(private val rnd: Random = Random.Default) {
    val maxErros = 7
    var tema = TEMAS[0]
    var palavra = ""
    val usadas = LinkedHashSet<Char>()

    val erros get() = usadas.count { !tem(it) }
    val perdeu get() = erros >= maxErros
    val ganhou get() = palavra.isNotEmpty() && palavra.all { base(it) in usadas }
    val acabou get() = ganhou || perdeu

    fun tem(letra: Char) = palavra.any { base(it) == letra }

    fun novo(t: Tema) {
        val anterior = palavra
        tema = t
        palavra = t.palavras.filter { it != anterior }.random(rnd)
        usadas.clear()
    }

    fun jogar(letra: Char): Boolean = !acabou && usadas.add(letra)

    /** Letras a mostrar; null nas que faltam descobrir. */
    fun visivel(): List<Char?> = palavra.map { if (base(it) in usadas || perdeu) it.uppercaseChar() else null }

    fun guardar() = "${tema.nome};$palavra;${usadas.joinToString("")}"

    fun carregar(s: String?): Boolean {
        val p = s?.split(";") ?: return false
        if (p.size != 3 || p[1].isEmpty()) return false
        tema = TEMAS.firstOrNull { it.nome == p[0] } ?: return false
        palavra = p[1]
        usadas.clear()
        p[2].forEach { usadas.add(it) }
        return true
    }
}
