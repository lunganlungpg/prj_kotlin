package figures

import java.io.File
import java.util.Locale
import lesson18.Formula
import lesson18.X
import lesson18.derivative
import lesson18.invoke
import lesson18.plus
import lesson18.times

private const val INK = "#191919"
private const val MUTED = "#5f5f5f"
private const val BLUE = "#257de0"
private const val ORANGE = "#d4551a"

private fun Double.svg(): String = String.format(Locale.ROOT, "%.1f", this)

private class Svg(val width: Int, val height: Int, val title: String) {
    private val body = StringBuilder()

    fun line(x1: Double, y1: Double, x2: Double, y2: Double, colour: String, width: Double = 1.0, dash: String = "") {
        val dashes = if (dash.isEmpty()) "" else " stroke-dasharray=\"$dash\""
        add("""<line x1="${x1.svg()}" y1="${y1.svg()}" x2="${x2.svg()}" y2="${y2.svg()}" stroke="$colour" stroke-width="$width"$dashes/>""")
    }

    fun text(x: Double, y: Double, text: String, colour: String = INK, size: Int = 14, anchor: String = "start", bold: Boolean = false) {
        val weight = if (bold) " font-weight=\"600\"" else ""
        add("""<text x="${x.svg()}" y="${y.svg()}" fill="$colour" font-size="$size" text-anchor="$anchor"$weight>$text</text>""")
    }

    fun add(element: String) {
        body.append("  ").append(element).append('\n')
    }

    override fun toString() = """<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 $width $height" role="img" font-family="system-ui, Helvetica, Arial, sans-serif">
  <title>$title</title>
  <rect width="$width" height="$height" fill="#ffffff"/>
$body</svg>
"""
}

/** Lesson 11: which calls a list and a sequence make for map, filter, take(3) on 1..20. */
fun listOrSequence(): String {
    val svg = Svg(860, 330, "A list makes 40 calls and a sequence 12 calls for the same result")
    val cell = 32.0
    val left = 150.0

    fun panel(top: Double, name: String, visited: Int) {
        val calls = 2 * visited
        svg.text(20.0, top, "$name: $calls calls", bold = true, size = 16)
        listOf("map  n × n", "filter  even").forEachIndexed { row, label ->
            val y = top + 16 + row * (cell + 4)
            svg.text(left - 14, y + 21, label, MUTED, anchor = "end")
            for (n in 1..20) {
                val kept = row == 1 && n in listOf(2, 4, 6)
                val done = n <= visited
                val fill = if (!done) "#ffffff" else if (kept) ORANGE else BLUE
                val stroke = if (done) fill else "#c9c9c5"
                val x = left + (n - 1) * (cell + 2)
                svg.add("""<rect x="${x.svg()}" y="${y.svg()}" width="$cell" height="$cell" rx="3" fill="$fill" stroke="$stroke"/>""")
                svg.text(x + cell / 2, y + 21, "$n", if (done) "#ffffff" else MUTED, 13, "middle")
            }
        }
    }
    panel(34.0, "List", 20)
    panel(168.0, "Sequence", 6)
    svg.add("""<rect x="150" y="288" width="14" height="14" rx="2" fill="$BLUE"/>""")
    svg.text(172.0, 300.0, "called", MUTED)
    svg.add("""<rect x="250" y="288" width="14" height="14" rx="2" fill="$ORANGE"/>""")
    svg.text(272.0, 300.0, "called and kept", MUTED)
    svg.add("""<rect x="410" y="288" width="14" height="14" rx="2" fill="#ffffff" stroke="#c9c9c5"/>""")
    svg.text(432.0, 300.0, "never called", MUTED)
    return svg.toString()
}

/** Lesson 18: Newton's method settling on a root, and jumping between two points for ever. */
fun newtonSteps(): String {
    val svg = Svg(860, 380, "Newton's method settles for x squared minus 2 and cycles for x cubed minus 2x plus 2")

    fun panel(left: Double, title: String, f: Formula, xs: ClosedRange<Double>, ys: ClosedRange<Double>, start: Double, steps: Int) {
        val w = 370.0
        val top = 50.0
        val h = 270.0
        fun px(x: Double) = left + (x - xs.start) / (xs.endInclusive - xs.start) * w
        fun py(y: Double) = top + (ys.endInclusive - y) / (ys.endInclusive - ys.start) * h

        svg.text(left, 28.0, title, bold = true, size = 16)
        svg.line(left, py(0.0), left + w, py(0.0), MUTED)
        for (tick in kotlin.math.ceil(xs.start).toInt()..xs.endInclusive.toInt()) {
            svg.line(px(tick.toDouble()), py(0.0), px(tick.toDouble()), py(0.0) + 5, MUTED)
            svg.text(px(tick.toDouble()), top + h + 20, "$tick", MUTED, 13, "middle")
        }
        svg.text(left + w / 2, top + h + 42, "x", MUTED, 13, "middle")
        val curve = (0..120).map { xs.start + it * (xs.endInclusive - xs.start) / 120 }
            .filter { f(it) in ys }
            .joinToString(" ") { "${px(it).svg()},${py(f(it)).svg()}" }
        svg.add("""<polyline points="$curve" fill="none" stroke="$BLUE" stroke-width="2.5"/>""")

        var x = start
        repeat(steps) {
            val next = x - f(x) / f.derivative()(x)
            svg.line(px(x), py(0.0), px(x), py(f(x)), ORANGE, 1.2, "3 3")
            svg.line(px(x), py(f(x)), px(next), py(0.0), ORANGE, 1.6)
            svg.add("""<circle cx="${px(x).svg()}" cy="${py(f(x)).svg()}" r="4" fill="$ORANGE"/>""")
            x = next
        }
        svg.add("""<circle cx="${px(start).svg()}" cy="${py(0.0).svg()}" r="4.5" fill="#ffffff" stroke="$ORANGE" stroke-width="2"/>""")
    }
    panel(30.0, "f(x) = x² − 2, start at 3: settles", X * X + -2.0, 0.0..3.4, -2.5..8.0, 3.0, 4)
    panel(460.0, "f(x) = x³ − 2x + 2, start at 0: cycles", X * X * X + -2.0 * X + 2.0, -2.2..1.6, -3.0..4.0, 0.0, 2)
    return svg.toString()
}

fun main() {
    File("figures").mkdirs()
    File("figures/list_or_sequence.svg").writeText(listOrSequence())
    File("figures/newton.svg").writeText(newtonSteps())
}
