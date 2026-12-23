package questions.slidingwindow.make_array_continuous.solution

private val examples = listOf(
    intArrayOf(4, 2, 5, 3) to 0,
    intArrayOf(1, 2, 3, 5, 6) to 1,
    intArrayOf(1, 10, 100, 1000) to 3
)

private val approaches = listOf<Pair<String, (IntArray) -> Int>>(
    "Bruteforce" to ::minOperationsBruteforce,
    "BinarySearch" to ::minOperationsBinarySearch,
    "SlidingWindow" to ::minOperationsSlidingWindow
)

fun main() {
    examples.forEach { (nums, expected) ->
        println("Input:         ${nums.contentToString()}")
        println("Expected:      $expected")

        approaches.forEach { (name, solution) ->
            val result = runCatching {
                solution(nums.copyOf()).toString()
            }.getOrElse {
                if (it is NotImplementedError) "not implemented yet" else throw it
            }
            println("${"$name:".padEnd(15)}$result")
        }

        println()
    }
}

