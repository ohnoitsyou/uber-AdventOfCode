package dev.dayoung.adventofcode.twentytwentysix

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils

class Day202602 : PuzzleSolution(2026, 2, false) {
    val markers = listOf('r', 'o', 'y', 'g', 'b', 'v', 'r', 'o', 'y', 'g', 'b', 'v')
    // Can't use the same order as markers, or even just flipping the marker order because we
    //   always want r's first, but then want the furthest out.
    //   So really it's: "remove 'r', flip the list, slap 'r' back in front"
    val weights= listOf('r', 'v', 'b', 'g', 'y', 'o')

    fun partOne(input: CharArray): Int {
        return input.fold('r' to 0) { acc, current ->
            current to acc.second + markers.subList(markers.indexOf(acc.first) + 1, markers.lastIndex + 1).indexOf(current) + 1
        }.second
    }

    fun partTwo(input: CharArray): Int {
        val sorted = input.sortedBy { weights.indexOf(it) }.toCharArray()
        return partOne(sorted)
    }

    val parser : (List<String>) -> CharArray = {
        it.first().toCharArray()
    }

    override fun solve(sampleMode: Boolean) {
        log.info { "2026 - Day 02" }
        val input = Utils.readInputResource("2026/two.txt", sampleMode)?.let { parser(it) }
        val ansOne = partOne(input!!)
        val ansTwo = partTwo(input)

        log.info { "Part 1: $ansOne" }
        log.info { "Part 2: $ansTwo" }
    }
}