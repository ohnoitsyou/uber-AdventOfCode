package dev.dayoung.adventofcode.twentytwentyfive

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils

class Day202510 : PuzzleSolution(2025, 10) {
    data class Machine(val lights: String, val buttons: List<List<Int>>, val joltage: List<Int>) {
        companion object {
            fun parse(input: String): Machine {
                val lights = input.substring(1, input.indexOf(']'))
                val buttons = input.substring(input.indexOf(']') + 2, input.indexOf('{') - 1)
                    .split(" ")
                    .map { it.drop(1).dropLast(1) }
                    .map { it.split(',').map { it.toInt() } }
                val joltage = input.substring(input.indexOf('{') + 1, input.indexOf('}')).split(",").map { it.toInt() }
                return Machine(lights, buttons, joltage)
            }
        }
    }

    override fun solve(sampleMode: Boolean) {
        Utils.readInputResource("2025/10.txt", sampleMode)?.let {
            log.info { "Machines: ${it.map { Machine.parse(it) }}" }
        }
    }
}

fun main() = Day202510().solve(true)
