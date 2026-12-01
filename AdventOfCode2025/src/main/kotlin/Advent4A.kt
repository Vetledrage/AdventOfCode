import java.io.File

object Advent4A {
    //GPT solution
    fun solve() {
        val file = File("src/main/kotlin/input4.csv")
        // Read full input into a grid
        val grid = file.readLines().filter { it.isNotBlank() }
            .map { line -> line.toCharArray().toTypedArray() }
        val rows = grid.size
        val cols = grid[0].size
        var accessible = 0
        // Directions (8 neighbors)
        val directions = listOf(
            Pair(-1, -1), Pair(-1, 0), Pair(-1, 1),
            Pair(0, -1),              Pair(0, 1),
            Pair(1, -1), Pair(1, 0), Pair(1, 1)
        )
        // Scan entire grid
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                if (grid[r][c] == '@') {
                    var neighborCount = 0
                    for ((dr, dc) in directions) {
                        val nr = r + dr
                        val nc = c + dc
                        if (nr in 0 until rows && nc in 0 until cols) {
                            if (grid[nr][nc] == '@')
                                neighborCount++
                        }
                    }
                    // Fewer than 4 neighbors → accessible
                    if (neighborCount < 4)
                        accessible++
                }
            }
        }

        println("Accessible rolls: $accessible")
    }
}

fun main() {
    Advent4A.solve()
}
