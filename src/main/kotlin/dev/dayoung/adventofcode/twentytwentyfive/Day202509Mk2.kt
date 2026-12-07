package dev.dayoung.adventofcode.twentytwentyfive

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils
import dev.dayoung.adventofcode.structures.Vec2i
import dev.dayoung.adventofcode.structures.toVec2iList
import dev.dayoung.adventofcode.toComboTripleLongBy
import kotlin.math.abs

class Day202509Mk2 : PuzzleSolution(2025, 9) {
    override fun solve(sampleMode: Boolean) {
        val points = Utils.readInputResource("2025/09.txt", sampleMode)?.toVec2iList()
        val areaCache = points!!.toComboTripleLongBy { i: Vec2i, j: Vec2i -> abs(i.x - j.x + 1).toLong() * abs(i.y - j.y + 1).toLong() }
        val rectangleCache = areaCache.map {
            Rectangle(it.first, it.second)
        }
        val ar = rectangleCache.withArea()
        val sortedR = ar.sortedBy { it.area }
        val maxInside = sortedR.first { rect ->
            points.none { rect.rectangle.isPointInside(it) }
        }
        maxInside.logit()
    }
}

class Rectangle(p1: Vec2i, p2: Vec2i) {
    val ul = Vec2i(minOf(p1.x, p2.x), minOf(p1.y, p2.y))
    val lr = Vec2i(maxOf(p1.x, p2.x), maxOf(p1.y, p2.y))
    val ll = Vec2i(ul.x, lr.y)
    val ur = Vec2i(lr.x, ul.y)
    val xr = IntRange(ul.x, lr.x)
    val yr = IntRange(ul.y, lr.y)

    fun isPointInside(p1: Vec2i): Boolean {
        return p1.x in xr && p1.y in yr
    }
}

class AreaRectangle(val rectangle: Rectangle, val area: Long) {}

fun Rectangle.withArea() =
    AreaRectangle(this, (this.ul.x - this.lr.x + 1).toLong() * (this.ul.y - this.ur.y + 1).toLong())

fun Iterable<Rectangle>.withArea() = map { it.withArea() }

fun main() = Day202509Mk2().solve(true)
