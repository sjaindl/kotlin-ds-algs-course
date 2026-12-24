package questions.slidingwindow.smallest_range_k_lists

import questions.slidingwindow.smallest_range_k_lists.solution.smallestRangeMinPointer
import questions.slidingwindow.smallest_range_k_lists.solution.smallestRangeSlidingWindow
import kotlin.test.Test
import kotlin.test.assertContentEquals

class SmallestRangeKListsTest {

    private data class Case(val nums: List<List<Int>>, val expected: IntArray)

    private val cases = listOf(
        Case(
            nums = listOf(listOf(4, 10, 15, 24, 26), listOf(0, 9, 12, 20), listOf(5, 18, 22, 30)),
            expected = intArrayOf(20, 24) // example 1
        ),
        Case(
            nums = listOf(listOf(1, 2, 3), listOf(1, 2, 3), listOf(1, 2, 3)),
            expected = intArrayOf(1, 1) // example 2
        ),
        Case(
            nums = listOf(listOf(-5, -4, -3), listOf(-2, -1), listOf(-6, -2, 0)),
            expected = intArrayOf(-3, -2) // negative numbers
        ),
        Case(
            nums = listOf(listOf(1, 5), listOf(2, 6), listOf(3, 7)),
            expected = intArrayOf(1, 3) // tie width 2: choose smaller left than [5,7]
        ),
        Case(
            nums = listOf(listOf(1), listOf(2), listOf(3)),
            expected = intArrayOf(1, 3) // one value per list
        ),
        Case(
            nums = listOf(listOf(1, 2, 2, 2), listOf(2, 2, 3), listOf(2)),
            expected = intArrayOf(2, 2) // duplicates across lists
        ),
        Case(
            nums = listOf(listOf(3, 5, 8)),
            expected = intArrayOf(3, 3) // k = 1: a single value covers the only list
        ),
        Case(
            nums = listOf(listOf(-100_000), listOf(100_000)),
            expected = intArrayOf(-100_000, 100_000) // bounds: the widest possible range
        )
    )

    private fun verify(solution: (List<List<Int>>) -> IntArray) {
        cases.forEach { (nums, expected) ->
            assertContentEquals(expected, solution(nums), "nums = $nums")
        }
    }

    @Test
    fun `starter solution`() {
        verify(::smallestRange)
    }

    @Test
    fun `min pointer solution`() {
        verify(::smallestRangeMinPointer)
    }

    @Test
    fun `sliding window solution`() {
        verify(::smallestRangeSlidingWindow)
    }
}
