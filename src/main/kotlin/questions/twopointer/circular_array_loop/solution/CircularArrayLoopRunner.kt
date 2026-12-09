package questions.twopointer.circular_array_loop.solution

private val examples = listOf(
    intArrayOf(2, -1, 1, 2, 2) to true,
    intArrayOf(-1, -2, -3, -4, -5, 6) to false,
    intArrayOf(1, -1, 5, 1, 4) to true
)

private val approaches = listOf<Pair<String, (IntArray) -> Boolean>>(
    "Bruteforce" to ::circularArrayLoopBruteforce,
    "FastSlow" to ::circularArrayLoopFastSlow
)

fun main() {
    examples.forEach { (nums, expected) ->
        println("Input:       ${nums.contentToString()}")
        println("Expected:    $expected")

        approaches.forEach { (name, solution) ->
            val result = runCatching {
                solution(nums.copyOf()).toString()
            }.getOrElse {
                if (it is NotImplementedError) "not implemented yet" else throw it
            }
            println("${"$name:".padEnd(13)}$result")
        }

        println()
    }
}
