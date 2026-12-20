package toolbox.slidingwindow

import kotlin.test.Test
import kotlin.test.assertEquals

class SlidingWindowToolboxTest {

    private data class Case(
        val nums: IntArray,
        val k: Int,
        val longest: Int,
        val shortest: Int,
        val atMost: Long,
        val atLeast: Long,
        val exactly: Long
    )

    private val n = 100_000
    private val all = n.toLong() * (n + 1) / 2

    private val distinctCases = listOf(
        Case(intArrayOf(1, 2, 1, 2, 3), 2, 4, 2, 12, 10, 7),
        Case(intArrayOf(1, 2, 1, 3, 4), 3, 4, 3, 13, 5, 3),
        Case(intArrayOf(1, 1, 1), 2, 3, -1, 6, 0, 0), // fewer than k distinct values in nums
        Case(intArrayOf(1), 1, 1, 1, 1, 1, 1), // single element
        Case(intArrayOf(2, 2, 2, 2), 1, 4, 1, 10, 10, 10), // all equal values
        Case(intArrayOf(1, 2, 3, 4), 4, 4, 4, 10, 1, 1), // k == n, all distinct: only the whole array
        Case(intArrayOf(1, 2, 2, 1), 3, 4, -1, 10, 0, 0), // k == n with duplicates: no window reaches k
        Case(intArrayOf(1, 1, 2, 2, 2, 3), 1, 3, 1, 10, 21, 10), // k == 1: runs of equal values
        Case(intArrayOf(1, 2, 3, 4, 5), 2, 2, 2, 9, 10, 4), // all distinct
        Case(intArrayOf(1, 1, 1, 1, 2, 3), 3, 6, 3, 21, 4, 4), // shortest window at the end
        Case(intArrayOf(3, 3, 3, 1, 2, 1, 1, 3), 3, 8, 3, 36, 14, 14), // shortest window needs shrinking from the left
        Case(intArrayOf(4, 1, 1, 2, 4, 3, 3, 2), 3, 5, 3, 27, 17, 8), // windows grow and shrink several times
        Case(IntArray(n) { it + 1 }, 1, 1, 1, n.toLong(), all, n.toLong()), // large, all distinct
        Case(IntArray(n) { it + 1 }, n, n, n, all, 1, 1), // large, k == n
        Case(IntArray(n) { 1 }, 1, n, 1, all, all, all) // large, all equal: counts overflow Int
    )

    private fun label(case: Case) = "nums = ${case.nums.take(10)}${if (case.nums.size > 10) "..." else ""}, k = ${case.k}"

    @Test
    fun `max window sum`() {
        assertEquals(39, maxWindowSum(intArrayOf(1, 4, 2, 10, 23, 3, 1, 0, 20), 4))
        assertEquals(7, maxWindowSum(intArrayOf(3, -1, 7), 1)) // k == 1: the largest element
        assertEquals(6, maxWindowSum(intArrayOf(1, 2, 3), 3)) // k == n: only one window
        assertEquals(-7, maxWindowSum(intArrayOf(-5, -2, -8, -1), 2)) // negatives only
        assertEquals(2L * Int.MAX_VALUE, maxWindowSum(IntArray(3) { Int.MAX_VALUE }, 2)) // sum overflows Int
    }

    @Test
    fun `longest run`() {
        assertEquals(3, longestRun(intArrayOf(1, 1, 0, 1, 1, 1)) { it == 1 }) // longest run at the end
        assertEquals(2, longestRun(intArrayOf(1, 1, 0, 1)) { it == 1 }) // longest run at the start
        assertEquals(3, longestRun(intArrayOf(2, 4, 6)) { it % 2 == 0 }) // whole array
        assertEquals(0, longestRun(intArrayOf(1, 3)) { it % 2 == 0 }) // no element kept
        assertEquals(1, longestRun(intArrayOf(5)) { it > 0 }) // single element
        assertEquals(0, longestRun(intArrayOf()) { true }) // empty
    }

    @Test
    fun `max subarray sum`() {
        assertEquals(6, maxSubarraySum(intArrayOf(-2, 1, -3, 4, -1, 2, 1, -5, 4)))
        assertEquals(23, maxSubarraySum(intArrayOf(5, 4, -1, 7, 8))) // a negative inside is worth keeping
        assertEquals(3, maxSubarraySum(intArrayOf(2, -5, 3))) // reset after a negative sum
        assertEquals(-1, maxSubarraySum(intArrayOf(-3, -1, -2))) // negatives only: the largest element, not 0
        assertEquals(5, maxSubarraySum(intArrayOf(5))) // single element
        assertEquals(2L * Int.MAX_VALUE, maxSubarraySum(intArrayOf(Int.MAX_VALUE, Int.MAX_VALUE))) // sum overflows Int
    }

    @Test
    fun `longest at most k distinct`() {
        distinctCases.forEach { case ->
            assertEquals(case.longest, longestAtMostKDistinct(case.nums, case.k), label(case))
        }
    }

    @Test
    fun `shortest at least k distinct`() {
        distinctCases.forEach { case ->
            assertEquals(case.shortest, shortestAtLeastKDistinct(case.nums, case.k), label(case))
        }
    }

    @Test
    fun `count at most k distinct`() {
        distinctCases.forEach { case ->
            assertEquals(case.atMost, countAtMostKDistinct(case.nums, case.k), label(case))
        }
    }

    @Test
    fun `count at least k distinct`() {
        distinctCases.forEach { case ->
            assertEquals(case.atLeast, countAtLeastKDistinct(case.nums, case.k), label(case))
        }
    }

    @Test
    fun `count exactly k distinct`() {
        distinctCases.forEach { case ->
            assertEquals(case.exactly, countExactlyKDistinct(case.nums, case.k), label(case))
        }
    }
}
