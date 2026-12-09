package dev.dayoung.adventofcode.structures

fun <T> List<T>.permutationsSequence(take: Int = size): Sequence<List<T>> {
    require(take >= 0) { "take must be non-negative, got $take" }

    return sequence {
        if (take == 0) {
            yield(emptyList())
            return@sequence
        }
        if (isEmpty()) return@sequence

        val current = ArrayList<T>(take)

        suspend fun SequenceScope<List<T>>.backtrack() {
            if (current.size == take) {
                yield(ArrayList(current))
                return
            }

            for (element in this@permutationsSequence) {
                current.add(element)
                backtrack()
                current.removeAt(current.lastIndex)
            }
        }

        backtrack()
    }
}
