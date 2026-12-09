package questions.twopointer.trapping_rain_water

import questions.twopointer.trapping_rain_water.solution.trapBruteforce
import questions.twopointer.trapping_rain_water.solution.trapMaxArrays
import questions.twopointer.trapping_rain_water.solution.trapTwoPointers
import kotlin.test.Test
import kotlin.test.assertEquals

class TrappingRainWaterTest {

    private val n = 20_000

    private val cases = listOf(
        intArrayOf(0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1) to 6, // example 1
        intArrayOf(4, 2, 0, 3, 2, 5) to 9, // example 2
        intArrayOf(5) to 0, // single bar
        intArrayOf(3, 4) to 0, // two bars: no room for water
        intArrayOf(0, 0, 0) to 0, // no bars at all
        intArrayOf(2, 2, 2) to 0, // flat
        intArrayOf(1, 2, 3, 4) to 0, // ascending: no right wall
        intArrayOf(4, 3, 2, 1) to 0, // descending: no left wall
        intArrayOf(3, 0, 3) to 3, // one valley
        intArrayOf(5, 0, 0, 0, 5) to 15, // wide valley
        intArrayOf(4, 2, 2, 4) to 4, // flat bottom
        intArrayOf(2, 0, 5, 0, 3) to 5, // the lower wall limits each valley
        intArrayOf(3, 1, 3, 1, 3) to 4, // equal walls
        intArrayOf(1, 0, 2, 0, 1) to 2, // highest bar in the middle
        intArrayOf(100_000, 0, 100_000) to 100_000, // bounds: highest bars
        IntArray(n) { if (it % 2 == 0) 100_000 else 0 } to 9_999 * 100_000, // 9999 valleys between high bars
        IntArray(n) { if (it == 0 || it == n - 1) 100_000 else 0 } to (n - 2) * 100_000 // largest possible total, still fits in an Int
    )

    private fun verify(solution: (IntArray) -> Int) {
        cases.forEach { (height, expected) ->
            val input = if (height.size > 20) "[${height.take(5).joinToString()}, …] (size ${height.size})" else height.contentToString()
            assertEquals(expected, solution(height), "height = $input")
        }
    }

    @Test
    fun `starter solution`() {
        verify(::trap)
    }

    @Test
    fun `bruteforce solution`() {
        verify(::trapBruteforce)
    }

    @Test
    fun `max arrays solution`() {
        verify(::trapMaxArrays)
    }

    @Test
    fun `two pointers solution`() {
        verify(::trapTwoPointers)
    }
}
