package questions.twopointer.circular_array_loop

import questions.twopointer.circular_array_loop.solution.circularArrayLoopBruteforce
import questions.twopointer.circular_array_loop.solution.circularArrayLoopFastSlow
import kotlin.test.Test
import kotlin.test.assertEquals

class CircularArrayLoopTest {

    private val n = 5000

    private val cases = listOf(
        intArrayOf(2, -1, 1, 2, 2) to true, // example 1
        intArrayOf(-1, -2, -3, -4, -5, 6) to false, // example 2: only a cycle of size 1
        intArrayOf(1, -1, 5, 1, 4) to true, // example 3: a mixed cycle first, a valid one later
        intArrayOf(1) to false, // single element: always a self-loop
        intArrayOf(1, 1) to true, // two elements, forward
        intArrayOf(-1, -1) to true, // two elements, backward
        intArrayOf(1, -1) to false, // two elements, mixed directions
        intArrayOf(2, 2) to false, // every index jumps to itself
        intArrayOf(3, 1, 2) to true, // self-loop at 0 (3 mod 3), valid cycle 1 -> 2 -> 1
        intArrayOf(-2, 1, -1, -2, -2) to false, // every walk ends in the mixed cycle 1 -> 2 -> 1
        intArrayOf(-2, 1, 1, 2) to true, // backward start 0 leads into the forward cycle 1 -> 2 -> 3 -> 1
        intArrayOf(1000, 1000) to false, // bounds: 1000 mod 2 = 0, self-loops
        intArrayOf(999, 999) to true, // bounds: 0 -> 1 -> 0
        intArrayOf(-1000, 1000, -999) to false, // bounds: every walk ends in the self-loop 2 -> 2
        IntArray(n) { 1 } to true, // one cycle through all 5000 indices
        IntArray(n) { if (it == n - 1) -(n - 1) else 1 } to false, // the long cycle back to 0 changes direction
        IntArray(n) { if (it % 2 == 0) 1 else -1 } to false // 2500 mixed cycles of length 2
    )

    private fun verify(solution: (IntArray) -> Boolean) {
        cases.forEach { (nums, expected) ->
            val input = if (nums.size > 20) "[${nums.take(5).joinToString()}, …] (size ${nums.size})" else nums.contentToString()
            assertEquals(expected, solution(nums.copyOf()), "nums = $input")
        }
    }

    @Test
    fun `starter solution`() {
        verify(::circularArrayLoop)
    }

    @Test
    fun `bruteforce solution`() {
        verify(::circularArrayLoopBruteforce)
    }

    @Test
    fun `fast slow solution`() {
        verify(::circularArrayLoopFastSlow)
    }
}
