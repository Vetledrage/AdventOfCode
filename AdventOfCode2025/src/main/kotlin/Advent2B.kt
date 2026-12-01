import java.io.File

object Advent2B {
    fun solve() {
        val file = File("src/main/kotlin/input2.csv")
        var sum = 0L
        file.forEachLine { line ->
            if (line.isNotBlank()) {
                val ranges = line.split(",")
                for (range in ranges) {
                    if (range.isBlank()) continue
                    val parts = range.split("-")
                    val start = parts[0].toLong()
                    val end = parts[1].toLong()
                    for (id in start..end) {
                        if (isInvalidId(id)) {
                            sum += id
                        }
                    }
                }
            }
        }

        println("PART 2: "+sum)
    }

    fun isInvalidId(id: Long): Boolean {
        val s = id.toString()
        val n = s.length
        for (blockLen in 1..(n / 2)) {
            if (n % blockLen != 0) continue
            val block = s.substring(0, blockLen)
            var ok = true
            var idx = 0
            while (idx < n) {
                if (!s.startsWith(block, idx)) {
                    ok = false
                    break
                }
                idx += blockLen
            }
            if (ok) {
                return true
            }
        }
        return false
    }
}

fun main() {
    Advent2B.solve()
}
