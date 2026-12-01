import java.io.File

object Advent1B {
    fun solve() {
        val file = File("src/main/kotlin/input.csv")
        var pos = 50
        var counter = 0
        file.forEachLine { line ->
            if (line.isNotBlank()) {
                val direction = line.first()
                val steps = line.drop(1).toInt()
                val delta = if (direction == 'R') 1 else -1
                repeat(steps) {
                    pos = (pos + delta).mod(100)
                    if (pos == 0) counter++
                }
            }
        }

        println(counter)
    }
}

fun main() {
    Advent1B.solve()
}
