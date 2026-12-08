package questions.twopointer.prefix_suffix_swap

import questions.twopointer.prefix_suffix_swap.solution.prefixSuffixSwapBruteforce
import questions.twopointer.prefix_suffix_swap.solution.prefixSuffixSwapReverseTrick
import questions.twopointer.prefix_suffix_swap.solution.prefixSuffixSwapThreeWay
import kotlin.test.Test
import kotlin.test.assertEquals

class PrefixSuffixSwapTest {

    private val large = "a".repeat(100_000) + "b".repeat(100_000) + "c".repeat(100_000)

    private val cases = listOf(
        "twopointr" to "pointrtwo", // example 1
        "123456789" to "456789123", // example 2
        "xyz" to "yzx", // example 3
        "" to "", // empty text
        "ab!" to "b!a", // one character per part
        "aaaaaa" to "aaaaaa", // all characters equal
        "ababab" to "ababab", // all parts equal: ab|ab|ab
        "aabbaa" to "bbaaaa", // prefix equals suffix
        "a b c " to "b c a ", // spaces
        "123456" to "345612" // two characters per part
    )

    // 3 * 10^5 characters: skipped for the O(n²) brute force, which would take minutes
    private val largeCase = large to "b".repeat(100_000) + "c".repeat(100_000) + "a".repeat(100_000)

    private fun verify(solution: (String) -> String, withLarge: Boolean = true) {
        (if (withLarge) cases + largeCase else cases).forEach { (text, expected) ->
            assertEquals(expected, solution(text), "text = \"${text.take(30)}\" (length ${text.length})")
        }
    }

    @Test
    fun `starter solution`() {
        verify(::prefixSuffixSwap)
    }

    @Test
    fun `bruteforce solution`() {
        verify(::prefixSuffixSwapBruteforce, withLarge = false)
    }

    @Test
    fun `three way solution`() {
        verify(::prefixSuffixSwapThreeWay)
    }

    @Test
    fun `reverse trick solution`() {
        verify(::prefixSuffixSwapReverseTrick)
    }
}
