package pt.martim.forca

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.view.View
import kotlin.math.min

/** Um boneco de neve que ganha uma peça por cada erro (7 peças). */
@SuppressLint("ViewConstructor")
class BonecoView(context: Context, private val jogo: Forca) : View(context) {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    private val path = Path()

    override fun onDraw(c: Canvas) {
        val u = min(width, height) / 100f
        c.save()
        c.translate(width / 2f, (height - 100 * u) / 2)
        c.scale(u, u)
        val e = jogo.erros
        val preto = Color.rgb(0x22, 0x22, 0x22)
        p.strokeCap = Paint.Cap.ROUND

        p.color = Color.rgb(0x6F, 0x95, 0xBD)
        c.drawRoundRect(-45f, 92f, 45f, 96f, 2f, 2f, p)
        if (e >= 4) {                                   // braços
            p.color = Color.rgb(0x9A, 0x6A, 0x3F)
            p.strokeWidth = 2.5f
            c.drawLine(-12f, 50f, -36f, 38f, p)
            c.drawLine(-29f, 41.5f, -32f, 33f, p)
            c.drawLine(12f, 50f, 36f, 38f, p)
            c.drawLine(29f, 41.5f, 32f, 33f, p)
        }
        p.color = Color.WHITE
        if (e >= 1) c.drawCircle(0f, 74f, 20f, p)
        if (e >= 2) c.drawCircle(0f, 50f, 15f, p)
        if (e >= 3) c.drawCircle(0f, 29f, 11f, p)
        if (e >= 5) {                                   // cachecol
            p.color = Color.rgb(0xD6, 0x45, 0x45)
            c.drawRoundRect(-11f, 36f, 11f, 41f, 2f, 2f, p)
            c.drawRoundRect(4f, 38f, 9f, 53f, 2f, 2f, p)
        }
        if (e >= 6) {                                   // chapéu
            p.color = preto
            c.drawRoundRect(-15f, 18f, 15f, 21f, 1f, 1f, p)
            c.drawRect(-9f, 5f, 9f, 19f, p)
        }
        if (e >= 7) {                                   // cara e botões
            p.color = preto
            c.drawCircle(-4f, 26f, 1.6f, p)
            c.drawCircle(4f, 26f, 1.6f, p)
            c.drawCircle(0f, 48f, 1.6f, p)
            c.drawCircle(0f, 56f, 1.6f, p)
            p.color = Color.rgb(0xF2, 0x8C, 0x28)
            path.reset()
            path.moveTo(0f, 28f)
            path.lineTo(11f, 30.5f)
            path.lineTo(0f, 32f)
            path.close()
            c.drawPath(path, p)
        }
        c.restore()
    }
}
