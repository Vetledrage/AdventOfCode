import java.io.File

object Advent2A {
    fun solve() {
        val file = File("src/main/kotlin/input2.csv")
        var sum = 0L
        file.forEachLine { line ->
            if (line.isNotBlank()) {
                val range = line.split(",")
                for (x in range){
                    val numbers = x.split("-")
                    val number1 =numbers[0].toLong()
                    val number2 = numbers[1].toLong()
                    for (i in number1..number2 ){
                        val mid=i.toString().length/2
                        val first = i.toString().substring(0, mid)
                        val second = i.toString().substring(mid)
                        if (first==second){
                            sum+=i
                        }
                }
                }
            }
            println("PART 1: "+sum)}}
}

fun main() {
    Advent2A.solve()
}
