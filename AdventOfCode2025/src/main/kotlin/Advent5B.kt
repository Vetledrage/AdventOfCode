import java.io.File

object Advent5B {
    fun solve() {
        val file = File("src/main/kotlin/input5.csv")
        val ranges = mutableListOf<LongRange>()
        var readingRanges = true
        file.forEachLine { line ->
            if (line.isBlank()) {
                readingRanges = false
                return@forEachLine
            }
            if (readingRanges) {
                val (start, end) = line.split('-').map { it.toLong() }
                ranges.add(start..end)
            }
        }
        println( countFreshIds(mergeRanges(ranges)))
    }

    fun mergeRanges(ranges: List<LongRange>): List<LongRange> {
        if (ranges.isEmpty()) return emptyList()
        val sorted = ranges.sortedBy { it.first }
        val merged = mutableListOf<LongRange>()
        for (range in sorted) {
            if (merged.isEmpty()) {
                merged.add(range)
            } else {
                val last = merged.last()
                if (range.first <= last.last + 1) {
                    merged[merged.lastIndex] =
                        last.first..maxOf(last.last, range.last)
                } else {
                    merged.add(range)
                }
            }
        }
        return merged
    }

    fun countFreshIds(ranges: List<LongRange>): Long {
        return ranges.sumOf { it.last - it.first + 1 }
    }
}

fun main() {
    Advent5B.solve()
}
