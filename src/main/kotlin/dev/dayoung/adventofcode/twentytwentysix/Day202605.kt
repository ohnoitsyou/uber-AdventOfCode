package dev.dayoung.adventofcode.twentytwentysix

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils
import dev.dayoung.adventofcode.structures.permutationsSequence
import kotlin.time.measureTimedValue

class Day202605 : PuzzleSolution(2026, 5, true) {
    fun interface ButtonAction {
        fun invoke(display: String): String
    }

    private fun executeButtons(buttons: List<ButtonAction>): String {
        return buttons.fold("0") { acc, button -> button.invoke(acc) }
    }

    private fun parseToButtons(input: String): List<ButtonAction> {
        return input.split(" ").map { str ->
            val inst = str.drop(1).dropLast(1)
            when {
                inst.contains("oct") -> ButtonAction { d -> d.toInt().toString(8).takeUnless { it.length > 4 } ?: d }
                inst.contains("bksp") -> ButtonAction { d -> d.dropLast(1).takeUnless { it.isBlank() } ?: "0" }
                inst.contains("*") -> ButtonAction { d -> (d.toInt() * inst.takeLast(1).toInt()).toString().takeUnless { it.length > 4 } ?: d }
                inst.contains("/") -> ButtonAction { d -> (d.toInt() / inst.takeLast(1).toInt()).toString().takeUnless { it.length > 4 } ?: d }
                inst.contains("->") -> ButtonAction { d -> d.replace(inst.take(1), inst.takeLast(1)).takeUnless { it.length > 4 } ?: d }
                else -> ButtonAction { d -> "$d$inst".toInt().toString().takeUnless { it.length > 4 } ?: d }
            }
        }
    }

    /**
     * This can use some improvement, namely actually using the sequence properly
     */
    fun partOne(buttons: List<ButtonAction>): Int {
        return (1 .. 3).flatMap { take ->
            buttons.permutationsSequence(take)
        }.asSequence().map {
            val res = executeButtons(it)
            res to it
        }.distinctBy { it.first.toInt() }.sumOf { it.first.toInt() }
    }

    // Algo borrowed from yellowbluesky on github: https://raw.githubusercontent.com/yellowbluesky/AdventOfCode26/refs/heads/main/day5part2.kt
    /**
     * I didn't think to use recursion and I also didn't see the optimization about
     *   1: being over 9999 and
     *   2: using a set to see if continuing had value
     * I was attempting to use the sequence as in part 1, but I think even that's flawed
     *   a bit (resolving the sequence early instead of fully using it)
     */
    fun partTwo(actions: List<ButtonAction>): Int {
        val reachable = mutableSetOf<Int>()
        fun stackActions(display: String) {
            if(display.toInt() > 9999 || !reachable.add(display.toInt())) return
            else actions.forEach { action -> stackActions(action.invoke(display)) }
        }
        stackActions("0")
        // I probably should change away from using a string...
        return reachable.sum()
    }

    val parser : (List<String>) -> (List<ButtonAction>) = { parseToButtons(it.first()) }

    override fun solve(sampleMode: Boolean) {
        log.info { "2026 - Day 05" }
        val input = Utils.readInputResource("2026/five.txt", sampleMode)?.let { parser(it) } ?: listOf()
        val ansOne = measureTimedValue {
            partOne(input)
        }
        log.info { "Part one executed in: ${ansOne.duration.inWholeMilliseconds}ms" }

        val ansTwo = measureTimedValue {
            partTwo(input)
        }
        log.info { "Part two executed in: ${ansTwo.duration.inWholeMilliseconds}ms" }

        log.info { "Part 1: ${ansOne.value}" }
        log.info { "Part 2: ${ansTwo.value}" }
    }
}

fun main() {
    Day202605().solve(false)
}
