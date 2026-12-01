import java.io.File

object Advent1A {
    fun solve() {
        val file = File("src/main/kotlin/input.csv")
        var sum = 50
        var counter = 0
        file.forEachLine { line ->
            if (line.isNotBlank()) {
                val direction = line.first()
                val value = line.substring(1).toInt()
                sum = if (direction == 'R') {
                    (sum + value) % 100
                } else {
                    (sum - value) % 100
                }
                if (sum < 0) sum += 100
                if (sum == 0) counter++
            }
        }
        println(counter)
    }
}

fun main() {
    Advent1A.solve()
}
