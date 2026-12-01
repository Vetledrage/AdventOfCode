import java.io.File
import java.math.BigInteger

object Advent3A {
    fun solve() {
        val file = File("src/main/kotlin/input3.csv")
        var sum = 0
        file.forEachLine { line ->
            if (line.isNotBlank()) {
                val digits = line.map { it.digitToInt() }
                var maxJoltage = 0
                for (i in 0 until digits.size - 1) {
                    for (j in i + 1 until digits.size) {
                        val value = digits[i] * 10 + digits[j]
                        if (value > maxJoltage) {
                            maxJoltage = value
                        }
                    }
                }
                sum += maxJoltage
            }
        }

        println(sum)
    }
}

fun main() {
    Advent3A.solve()
}
