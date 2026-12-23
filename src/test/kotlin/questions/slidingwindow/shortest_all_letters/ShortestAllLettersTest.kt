package questions.slidingwindow.shortest_all_letters

import questions.slidingwindow.shortest_all_letters.solution.shortestAllLettersBruteForce
import questions.slidingwindow.shortest_all_letters.solution.shortestAllLettersSlidingWindow
import kotlin.test.Test
import kotlin.test.assertEquals

class ShortestAllLettersTest {

    private val n = 100_000

    private val cases = listOf(
        Triple("bananas", "nab", 3), // example 1
        Triple("bananas", "nna", 3), // example 2: sub needs two n's
        Triple("bananas", "bb", -1), // example 3: string has only one b
        Triple("abc", "z", -1), // a letter of sub is missing
        Triple("ab", "a", 1), // a single letter at the start
        Triple("ab", "b", 1), // a single letter at the end
        Triple("cba", "ab", 2), // the order of the letters does not matter
        Triple("aaab", "ab", 2), // the rare letter at the end
        Triple("baaa", "ab", 2), // the rare letter at the start
        Triple("abacaba", "cb", 3), // the shortest window is in the middle
        Triple("aabbcc", "abc", 4), // the window has to keep a duplicate inside
        Triple("cabbbbbbac", "abc", 3), // the first window is the shortest, a later one is longer
        Triple("abcab", "aab", 4), // a repeated letter in sub
        Triple("abcab", "ccc", -1), // not enough copies of a letter
        Triple("abcdefghijklmnopqrstuvwxyzz", "zyxwvutsrqponmlkjihgfedcba", 26) // all 26 letters
    )

    // too slow for the brute force
    private val largeCases = listOf(
        Triple("a".repeat(n / 2) + "b" + "a".repeat(n / 2 - 1), "ab", 2), // large, one b in the middle
        Triple("b" + "a".repeat(n - 2) + "c", "bc", n), // large, the window is the whole string
        Triple("a".repeat(n), "b", -1), // large, no valid window
        Triple("a".repeat(n), "a".repeat(n - 1), n - 1), // large sub
        Triple(String(CharArray(n) { 'a' + it % 26 }), "zyxwvutsrqponmlkjihgfedcba", 26) // large, alphabet repeated
    )

    private fun describe(s: String) = if (s.length > 30) "\"${s.take(30)}...\" (${s.length} letters)" else "\"$s\""

    private fun verify(solution: (String, String) -> Int, includeLarge: Boolean = true) {
        (if (includeLarge) cases + largeCases else cases).forEach { (string, sub, expected) ->
            assertEquals(expected, solution(string, sub), "string = ${describe(string)}, sub = ${describe(sub)}")
        }
    }

    @Test
    fun `starter solution`() {
        verify(::shortestAllLetters)
    }

    @Test
    fun `brute force solution`() {
        verify(::shortestAllLettersBruteForce, includeLarge = false)
    }

    @Test
    fun `sliding window solution`() {
        verify(::shortestAllLettersSlidingWindow)
    }
}
