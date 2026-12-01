import java.io.File
import java.math.BigInteger

object Advent3B {
    fun solve() {
        val file = File("src/main/kotlin/input3.csv")
        var total = BigInteger.ZERO
        file.forEachLine { line ->
            if (line.isNotBlank()) {
                val digits = line.map { it }
                val toRemove = digits.size - 12
                var removalsLeft = toRemove
                val stack = ArrayDeque<Char>()
                for (d in digits) {
                    while (
                        stack.isNotEmpty() &&
                        removalsLeft > 0 &&
                        stack.last() < d
                    ) {
                        stack.removeLast()
                        removalsLeft--
                    }
                    stack.addLast(d)
                }
                val resultDigits = stack.take(12).joinToString("")
                total += BigInteger(resultDigits)
            }
        }

        println(total)
    }
}

fun main() {
    Advent3B.solve()
}
