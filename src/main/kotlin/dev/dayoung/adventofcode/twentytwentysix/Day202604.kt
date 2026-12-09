package dev.dayoung.adventofcode.twentytwentysix

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils
import kotlin.time.measureTimedValue

class Day202604 : PuzzleSolution(2026, 4, true) {
    val validColors = listOf('r', 'o', 'y', 'g', 'b', 'v')

    fun isSingleCharacter(value: List<Char>): Boolean {
        return value.toSet().let { it.size == 1 || (it.size == 2 && it.contains('?')) }
    }

    fun findPatternLen(value: String): Int {
        // bail early because we know the answer
        if (isSingleCharacter(value.toList())) { return 1 }

        for(len in 1 .. value.length) {
            val prefix = value.take(len)
            val patternCombos = replaceWildcardRecursive(prefix)
            if(patternCombos.any {barcodeMatch(it, value) }) return len
        }
        error("Should have found match")
    }

    /**
     * Recursively replace '?'s with one of the valid colors
     * Basically brute force all possible barcodes until no '?'s are left
     */
    fun replaceWildcardRecursive(prefix: String): List<String> {
        if ('?' !in prefix) return listOf(prefix)
        return validColors.map { prefix.replaceFirst('?', it) }.flatMap { replaceWildcardRecursive(it) }
    }

    fun barcodeMatch(input: String, barcode: String): Boolean {
        return barcode.indices.all { idx ->
            barcode[idx] == '?' || input[idx % input.length] == barcode[idx]
        }
    }

    fun partOne(input: List<String>): Int {
        return input.sumOf { barcode ->
            findPatternLen(barcode)
        }
    }

    fun partTwo(input: List<String>): Int {
        val single = input.joinToString("")
        length@for(prefixSize in 1000 .. single.length) {
            val chunks = single.chunked(prefixSize)
            val targetPattern = chunks.first().toMutableList()
            chunks.drop(1).forEach { chunk ->
                chunk.indices.forEach { idx ->
                    when {
                        chunk[idx] == '?' -> {}
                        targetPattern[idx] == '?' -> targetPattern[idx] = chunk[idx]
                        targetPattern[idx] != chunk[idx] -> continue@length
                    }
                }
            }
            return prefixSize
        }
        error("Should have found match")
    }

    val parser : (List<String>) -> List<String> = { it }

    override fun solve(sampleMode: Boolean) {
        log.info { "2026 - Day 04" }
        val input = Utils.readInputResource("2026/four.txt", sampleMode)?.let { parser(it) }
        val ansOne = measureTimedValue {
            partOne(input!!)
        }
        log.info { "Part one executed in: ${ansOne.duration.inWholeMilliseconds}ms" }

        val ansTwo = measureTimedValue {
            partTwo(input!!)
        }
        log.info { "Part two executed in: ${ansTwo.duration.inWholeMilliseconds}ms" }

        log.info { "Part 1: ${ansOne.value}" }
        log.info { "Part 2: ${ansTwo.value}" }
    }
}

fun main() {
    Day202604().solve(false)
}