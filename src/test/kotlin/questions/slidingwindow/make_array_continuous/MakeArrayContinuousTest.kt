package questions.slidingwindow.make_array_continuous

import questions.slidingwindow.make_array_continuous.solution.minOperationsBinarySearch
import questions.slidingwindow.make_array_continuous.solution.minOperationsBruteforce
import questions.slidingwindow.make_array_continuous.solution.minOperationsSlidingWindow
import kotlin.test.Test
import kotlin.test.assertEquals

class MakeArrayContinuousTest {

    private val cases = listOf(
        intArrayOf(4, 2, 5, 3) to 0, // example 1
        intArrayOf(1, 2, 3, 5, 6) to 1, // example 2
        intArrayOf(1, 10, 100, 1000) to 3, // example 3
        intArrayOf(1) to 0, // single element
        intArrayOf(2, 2, 2, 2) to 3, // all equal
        intArrayOf(1, 2, 3, 4, 5) to 0, // already continuous
        intArrayOf(8, 5, 9, 9, 8, 4) to 2, // duplicates and gaps
        intArrayOf(1, 2, 3, 3, 3) to 2, // duplicates inside target range
        intArrayOf(10, 11, 12, 50, 51) to 2, // best window is a prefix
        intArrayOf(50, 51, 10, 11, 12) to 2, // same values shuffled
        intArrayOf(1_000_000_000, 999_999_999, 999_999_998) to 0, // upper bound adjacent
        intArrayOf(1, 1_000_000_000) to 1 // bounds: smallest and largest value, far apart
    )

    private fun verify(solution: (IntArray) -> Int) {
        cases.forEach { (nums, expected) ->
            assertEquals(expected, solution(nums.copyOf()), "nums = ${nums.contentToString()}")
        }
    }

    @Test
    fun `starter solution`() {
        verify(::minOperations)
    }

    @Test
    fun `bruteforce solution`() {
        verify(::minOperationsBruteforce)
    }

    @Test
    fun `binary search solution`() {
        verify(::minOperationsBinarySearch)
    }

    @Test
    fun `sliding window solution`() {
        verify(::minOperationsSlidingWindow)
    }
}

