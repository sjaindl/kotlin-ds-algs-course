package questions.twopointer.trapping_rain_water.solution

private val examples = listOf(
    intArrayOf(0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1) to 6,
    intArrayOf(4, 2, 0, 3, 2, 5) to 9
)

private val approaches = listOf<Pair<String, (IntArray) -> Int>>(
    "Bruteforce" to ::trapBruteforce,
    "MaxArrays" to ::trapMaxArrays,
    "TwoPointers" to ::trapTwoPointers
)

fun main() {
    examples.forEach { (height, expected) ->
        println("Input:        ${height.contentToString()}")
        println("Expected:     $expected")

        approaches.forEach { (name, solution) ->
            val result = runCatching {
                solution(height).toString()
            }.getOrElse {
                if (it is NotImplementedError) "not implemented yet" else throw it
            }
            println("${"$name:".padEnd(14)}$result")
        }

        println()
    }
}
