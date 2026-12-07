package dev.dayoung.adventofcode.twentytwentysix

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils
import dev.dayoung.adventofcode.structures.Grid
import dev.dayoung.adventofcode.structures.Vec2i
import kotlin.time.measureTime

typealias P1Input = Grid<Char>
typealias P2Input = Grid<Char>

class Day202603 : PuzzleSolution(2026, 3, true) {
    fun testAnchor(input: P1Input) {
        val squares = input.coords.filter { input[it] == '#' && it.x < (input.width - 1) && it.y < (input.height - 1) }.sumOf { anchor ->
            val maxScale = minOf(input.width - anchor.x, input.height - anchor.y)
            (1 until maxScale).sumOf { scale ->
                val ul = anchor to input[anchor]
                val ur = (anchor + Vec2i(scale, 0)).let { it to input[it] }
                val ll = (anchor + Vec2i(0, scale)).let { it to input[it] }
                val lr = (anchor + Vec2i(scale, scale)).let { it to input[it] }
                input.printVisited(setOf(ul, ur, ll, lr).map { it.first }.toSet())
                println("UL: ${ul.first}(${ul.second}); UR: ${ur.first}(${ur.second}); LL: ${ll.first}(${ll.second}); LR: ${lr.first}(${lr.second})")
                val all = listOf(ul.second, ur.second, ll.second, lr.second).all { it == '#' }
                if(all) 1 else 0
            }.also { println("==========")}
        }
        println(squares)
    }

    fun testAnchor2(input: P1Input) {
        val anchors = input.coords.filter { input[it] == '#' && it.x < (input.width - 2) && it.y < (input.height - 2) }
        anchors.sumOf { anchor ->

            0
        }
    }

    fun partOne(input: P1Input): Int {
        val squareCount = (0 ..< input.width - 1).sumOf { xShift ->
            (0 ..< input.height - 1).sumOf { yShift->
                val scaleMod  = maxOf(xShift, yShift)
                if(input[xShift, yShift] == '#') {
                    (1..<(input.width - scaleMod)).sumOf { scale ->
                        val ul = input[0 + xShift, 0 + yShift]
                        val ur = input[0 + xShift, scale + yShift]
                        val ll = input[scale + xShift, 0 + yShift]
                        val lr = input[scale + xShift, scale + yShift]
                        val all = listOf(ul, ur, lr, ll).all { it == '#' }
                        if (all) 1 else 0
                    }
                } else { 0 }
            }
        }
        return squareCount
    }

    fun partTwo(input: P2Input): Int {
        val squareCount = (0 ..< input.width - 2).sumOf { xShift ->
            (0 ..< input.height - 1).sumOf { yShift->
                val scaleMod  = maxOf(xShift, yShift)
                (1..<(input.width - scaleMod)).sumOf { scale ->
                    val maxRot = input.width - xShift - 1
                    // Rotation isn't working quite yet
                    (1 ..< maxRot).sumOf { rotMod ->
                        val ul = input[0 + xShift, 0 + yShift]
                        val ur = input[0 + xShift, scale + yShift]
                        val ll = input[scale + xShift, 0 + yShift]
                        val lr = input[scale + xShift, scale + yShift]
                        log.info { "ul: $ul ${0 + xShift},${0 + yShift}" }
//                        log.info { "ul: $ul ${0 + xShift + rotMod},${0 + yShift}; ur: $ur ${0 + xShift}, ${scale + yShift + rotMod}; ll: $ll ${scale + xShift - rotMod},${0 + yShift}; lr: $lr ${scale + xShift},${scale + yShift - rotMod}" }
//                        log.info { "ul: $ul ${0 + xShift + rotMod},${0 + yShift}; ur: $ur ${0 + xShift}, ${scale + yShift + rotMod}; ll: $ll ${scale + xShift - rotMod},${0 + yShift}; lr: $lr ${scale + xShift},${scale + yShift - rotMod}" }
                        val all = listOf(ul, ur, lr, ll).all { it == '#' }
                        if (all) 1 else 0
                    }
                }
            }
        }
        return squareCount
    }

    val parser: (List<String>) -> Grid<Char> = { input ->
        Grid(input.joinToString("").toList(), input.first().length, input.size, Grid.ReturnDefault('.'))
    }

    fun getInput(sampleMode: Boolean): Grid<Char> {
        return Utils.readInputResource("2026/three.txt", sampleMode)?.let { parser(it) }!!
    }

    override fun solve(sampleMode: Boolean) {
        log.info { "2026 - Day 02" }
        val input = Utils.readInputResource("2026/three.txt", sampleMode)?.let { parser(it) }
        val ansOne = partOne(input!!)
        val ansTwo = partTwo(input) + ansOne

        log.info { "Part 1: $ansOne" }
        log.info { "Part 2: $ansTwo" }
    }
}

fun main() {
    val puzzle = Day202603()
    val input = puzzle.getInput(true)
    puzzle.testAnchor(input)
}
