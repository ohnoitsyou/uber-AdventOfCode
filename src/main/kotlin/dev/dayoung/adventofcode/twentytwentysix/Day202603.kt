package dev.dayoung.adventofcode.twentytwentysix

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils
import dev.dayoung.adventofcode.structures.Grid
import kotlin.time.measureTime

typealias P1Input = Grid<Char>
typealias P2Input = Grid<Char>

class Day202603 : PuzzleSolution(2026, 3, true) {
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
        Grid(input.joinToString("").toList(), input.first().length, input.size)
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
    println(measureTime {
        Day202603().solve(true)
    }.inWholeMilliseconds)
}