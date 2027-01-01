package pt.martim.forca

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.PorterDuff
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.view.ViewGroup.LayoutParams.WRAP_CONTENT
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val jogo = Forca()
    private lateinit var boneco: BonecoView
    private lateinit var txtTema: TextView
    private lateinit var txtPalavra: TextView
    private lateinit var mensagem: TextView
    private val teclas = HashMap<Char, Button>()
    private var escolhido: String? = null      // null = tema ao calhas
    private var vitorias = 0
    private var derrotas = 0

    private val prefs by lazy { getSharedPreferences("forca", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val fundo = Color.rgb(0x27, 0x4C, 0x77)
        window.statusBarColor = fundo
        escolhido = prefs.getString("tema", null)
        vitorias = prefs.getInt("vitorias", 0)
        derrotas = prefs.getInt("derrotas", 0)

        val dp = resources.displayMetrics.density
        fun px(v: Int) = (v * dp).toInt()

        val raiz = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(fundo)
        }
        fun texto(tamanho: Float): TextView {
            val t = TextView(this)
            t.setTextColor(Color.WHITE)
            t.textSize = tamanho
            t.gravity = Gravity.CENTER
            t.setPadding(px(12), px(6), px(12), px(4))
            raiz.addView(t, LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT))
            return t
        }
        texto(28f).apply {
            text = "Forca"
            paint.isFakeBoldText = true
            setPadding(px(12), px(16), px(12), 0)
        }
        txtTema = texto(18f)
        boneco = BonecoView(this, jogo)
        raiz.addView(boneco, LinearLayout.LayoutParams(MATCH_PARENT, 0, 1f))
        txtPalavra = texto(30f).apply {
            paint.isFakeBoldText = true
            maxLines = 1
        }
        mensagem = texto(18f)

        for (fila in listOf("ABCDEFG", "HIJKLMN", "OPQRSTU", "VWXYZ")) {
            val linha = LinearLayout(this)
            linha.setPadding(px(6), 0, px(6), 0)
            linha.setGravity(Gravity.CENTER)
            linha.weightSum = 7f
            for (l in fila) {
                val b = Button(this)
                b.text = l.toString()
                b.textSize = 20f
                b.setPadding(0, 0, 0, 0)
                b.minWidth = 0
                b.minimumWidth = 0
                b.setOnClickListener { jogar(l) }
                teclas[l] = b
                linha.addView(b, LinearLayout.LayoutParams(0, px(54), 1f))
            }
            raiz.addView(linha, LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT))
        }

        val botoes = LinearLayout(this)
        botoes.setPadding(px(6), px(8), px(6), 0)
        fun botao(nome: String, acao: () -> Unit) {
            val b = Button(this)
            b.text = nome
            b.setOnClickListener { acao() }
            botoes.addView(b, LinearLayout.LayoutParams(0, WRAP_CONTENT, 1f))
        }
        botao("Nova palavra") { novo() }
        botao("Tema") { escolherTema() }
        raiz.addView(botoes, LinearLayout.LayoutParams(MATCH_PARENT, WRAP_CONTENT).apply { bottomMargin = px(20) })
        setContentView(raiz)

        if (jogo.carregar(prefs.getString("jogo", null))) mostrar() else novo()
    }

    private fun jogar(l: Char) {
        if (!jogo.jogar(l)) return
        if (jogo.ganhou) vitorias++
        if (jogo.perdeu) derrotas++
        mostrar()
    }

    private fun novo() {
        jogo.novo(TEMAS.firstOrNull { it.nome == escolhido } ?: TEMAS.random())
        mostrar()
    }

    private fun escolherTema() {
        val nomes = listOf("Ao calhas") + TEMAS.map { it.nome }
        AlertDialog.Builder(this)
            .setTitle("Escolhe o tema")
            .setItems(nomes.toTypedArray()) { _, i ->
                escolhido = if (i == 0) null else nomes[i]
                prefs.edit().putString("tema", escolhido).apply()
                novo()
            }
            .show()
    }

    private fun mostrar() {
        txtTema.text = "${jogo.tema.nome}    Ganhas: $vitorias    Perdidas: $derrotas"
        txtPalavra.text = jogo.visivel().joinToString(" ") { (it ?: '_').toString() }
        mensagem.text = when {
            jogo.ganhou -> "Acertaste!"
            jogo.perdeu -> "O boneco ficou completo. Era esta a palavra."
            else -> "Erros: ${jogo.erros} de ${jogo.maxErros}"
        }
        for ((l, b) in teclas) {
            val usada = l in jogo.usadas
            b.isEnabled = !usada && !jogo.acabou
            if (usada) {
                val cor = if (jogo.tem(l)) Color.rgb(0x3F, 0x9C, 0x5A) else Color.rgb(0xB8, 0x4A, 0x45)
                b.background.mutate().setColorFilter(cor, PorterDuff.Mode.SRC_ATOP)
            } else b.background.mutate().clearColorFilter()
        }
        boneco.invalidate()
    }

    override fun onPause() {
        super.onPause()
        prefs.edit().putString("jogo", jogo.guardar())
            .putInt("vitorias", vitorias).putInt("derrotas", derrotas).apply()
    }
}
