package dev.dayoung.adventofcode.twentysixteen

import dev.dayoung.adventofcode.PuzzleSolution
import dev.dayoung.adventofcode.Utils

class Day201609 : PuzzleSolution(2016, 9) {
    val markerRx = Regex("""\((\d+)x(\d+)\)""")
    enum class FORMAT_VERSION {
        V1,
        V2
    }
    fun decompress(version: FORMAT_VERSION, input: String): String {
        return buildString {
            var idx = 0
            var readLength = 0
            while(idx < input.length) {
                if (input[idx] == '(') {
                    val close = input.indexOf(')', idx)
                    val decompress = input.substring(idx + 1, close)
                    val (chars, times) = decompress.split("x").let {
                        readLength += it[0].length + it[1].length + 3// (,x,)
                        idx += it[0].length + it[1].length + 3
                        it[0].toInt() to it[1].toInt()
                    }
                    idx = close + 1 + chars
                    readLength += chars
                    repeat(times) {
                        append(input.substring(close + 1, close + 1 + chars))
                    }
                } else {
                    append(input[idx])
                    readLength++
                    idx++
                }
            }
        }
    }
    fun decompressV2(input: String): Long {
        var count = 0L
        var idx = 0
        while(idx < input.length) {
            if(input[idx] == '(') {
                var sectionLength = 0L
                var jumpLength = 0
                val close = input.indexOf(')', idx)
                val marker = input.substring(idx + 1, close)
                val (chars, times) = marker.split("x").let {
                    jumpLength += it[0].length + it[1].length + 3 + it[0].toInt()
                    it[0].toInt() to it[1].toInt()
                }
                println("Outer marker: $chars, $times")
                val tgt = input.substring(close + 1, close + 1 + chars)
                val letterCount = tgt.count { it.isUpperCase() }
                sectionLength += letterCount
                if (markerRx.containsMatchIn(tgt)) {
                    markerRx.findAll(tgt).forEach {
                        val (c, t) = it.destructured.toList().map { i -> i.toInt() }
                        println("Inner marker: $c, $t, $letterCount")

                        sectionLength += c * t
                    }
                } else {
                    sectionLength = chars.toLong()
                }
                count += sectionLength * times.toLong()
                idx += jumpLength
            } else {
                count++
                idx++
            }
        }
        return count
    }

    fun decompressV3(input: String): Long {
        val ranges = mutableListOf<Triple<Int, Int, IntRange>>()
        var count = 0L
        var idx = 0
        while (idx < input.length) {
            if(input[idx] == '(') {
                val close = input.indexOf(')', idx)
                val marker = input.substring(idx + 1, close)
                val (chars, times) = marker.split("x").let {
                    idx += it[0].length + it[1].length + 3
                    it[0].toInt() to it[1].toInt()
                }
                ranges.add(Triple(chars, times, IntRange(close + 1, (close + 1 + chars))))
            } else {
                count++
                idx++
            }
        }
        for (range in ranges) {
            input.substring(range.first, range.second).count { it.isUpperCase() }
        }

        return 0L
    }

    fun partOne(input: String): Int {
        val str = decompress(FORMAT_VERSION.V1, input)
        println("Final string: $str")
//        println("$str == ABCBCDEFEFG: ${str == "ABCBCDEFEFG"}")
        println("Length: ${str.length}")
        return str.length
    }

    fun partTwo(input: String): Long {
        val str = decompressV3(input)
        return str
    }

    override fun solve(sampleMode: Boolean) {
        val line = "(27x12)(20x12)(13x14)(7x10)(1x12)A"
        Utils.readInputResource( "2016/nine-2-2.txt", sampleMode)?.let { lines ->
//            println("Part one: ${partOne(lines.first())}")
            println("Part two: ${partTwo(line)}")
        }
    }
}

fun main() {
    Day201609().solve(true)
}

class TreeNode<T>(
    val count: Int, val repeats: Int, val children: List<TreeNode<T>>
)
