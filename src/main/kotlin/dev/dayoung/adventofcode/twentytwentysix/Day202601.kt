package dev.dayoung.adventofcode.twentytwentysix

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils
import org.springframework.stereotype.Component

@Component
class Day202601 : PuzzleSolution(2026, 1, true) {
    fun part1(input: List<Pair<Int, Int>>): Int {
        return input.takeLast(3)
            .map { it.first }
            .fold(1) { acc, i -> acc * i }
    }

    fun part2(input: List<Pair<Int, Int>>): Int {
        return input.take(3)
            .map { it.first }
            .fold(1) { acc, i -> acc * i }
    }

    val parser : (List<String>) -> List<Pair<Int, Int>> = { lines: List<String> ->
        lines.map { it.toInt() }.groupingBy { it }.eachCount().toList().sortedBy { (_, count) -> count }
    }

    fun assertSample(part1: Int, part2: Int) {
        check(part1 == 186276) { "Part 1 value did not match: $part1 != 186276" }
        check(part2 == 193050) { "Part 2 value did not match: $part2 != 193050" }
    }

    override fun solve(sampleMode: Boolean) {
        log.info { "2026 - Day 01" }
        val input = Utils.readInputResource("2026/one.txt", sampleMode)?.let { parser(it) }
        val ans1 = part1(input!!)
        val ans2 = part2(input)
        if(sampleMode) {
            assertSample(ans1, ans2)
        }
        log.info { "Part 1: $ans1"}
        log.info { "Part 2: $ans2"}
    }
}