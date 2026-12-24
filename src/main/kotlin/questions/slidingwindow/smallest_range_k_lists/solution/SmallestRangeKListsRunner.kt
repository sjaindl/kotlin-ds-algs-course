package questions.slidingwindow.smallest_range_k_lists.solution

private data class Case(val nums: List<List<Int>>, val expected: IntArray)

private val examples = listOf(
    Case(
        nums = listOf(listOf(4, 10, 15, 24, 26), listOf(0, 9, 12, 20), listOf(5, 18, 22, 30)),
        expected = intArrayOf(20, 24)
    ),
    Case(
        nums = listOf(listOf(1, 2, 3), listOf(1, 2, 3), listOf(1, 2, 3)),
        expected = intArrayOf(1, 1)
    )
)

private val approaches = listOf<Pair<String, (List<List<Int>>) -> IntArray>>(
    "MinPointer" to ::smallestRangeMinPointer,
    "SlidingWindow" to ::smallestRangeSlidingWindow
)

fun main() {
    examples.forEach { (nums, expected) ->
        println("Input:         $nums")
        println("Expected:      ${expected.contentToString()}")

        approaches.forEach { (name, solution) ->
            val result = runCatching {
                solution(nums).contentToString()
            }.getOrElse {
                if (it is NotImplementedError) "not implemented yet" else throw it
            }
            println("${"$name:".padEnd(15)}$result")
        }

        println()
    }
}

