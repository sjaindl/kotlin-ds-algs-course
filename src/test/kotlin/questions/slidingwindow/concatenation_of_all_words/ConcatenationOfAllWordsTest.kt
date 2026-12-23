package questions.slidingwindow.concatenation_of_all_words

import questions.slidingwindow.concatenation_of_all_words.solution.findSubstringBruteforce
import questions.slidingwindow.concatenation_of_all_words.solution.findSubstringHashMap
import questions.slidingwindow.concatenation_of_all_words.solution.findSubstringSlidingWindow
import kotlin.test.Test
import kotlin.test.assertEquals

class ConcatenationOfAllWordsTest {

    private data class Case(val s: String, val words: Array<String>, val expected: List<Int>)

    private val cases = listOf(
        Case("barfoothefoobarman", arrayOf("foo", "bar"), listOf(0, 9)), // example 1
        Case("wordgoodgoodgoodbestword", arrayOf("word", "good", "best", "word"), emptyList()), // example 2
        Case("barfoofoobarthefoobarman", arrayOf("bar", "foo", "the"), listOf(6, 9, 12)), // example 3
        Case("aaaaaa", arrayOf("aa", "aa"), listOf(0, 1, 2)), // overlapping starts with duplicates
        Case(
            "lingmindraboofooowingdingbarrwingmonkeypoundcake",
            arrayOf("fooo", "barr", "wing", "ding", "wing"),
            listOf(13)
        ), // "wing" is needed twice
        Case("abcdef", arrayOf("ab", "cd", "ef"), listOf(0)), // one exact hit
        Case("abcdef", arrayOf("ab", "ce", "ef"), emptyList()), // one chunk mismatch
        Case("aaa", arrayOf("a", "a"), listOf(0, 1)), // single-char words
        Case("foobar", arrayOf("foo", "bar", "baz"), emptyList()), // s shorter than all words together
        Case("a".repeat(30) + "b".repeat(30), arrayOf("b".repeat(30), "a".repeat(30)), listOf(0)) // word length 30
    )

    private fun verify(cases: List<Case>, solution: (String, Array<String>) -> List<Int>) {
        cases.forEach { (s, words, expected) ->
            val input = "s = $s, words = ${words.contentToString()}"
            assertEquals(expected.sorted(), solution(s, words.copyOf()).sorted(), input)
        }
    }

    @Test
    fun `starter solution`() {
        verify(cases, ::findSubstring)
    }

    @Test
    fun `bruteforce solution`() {
        // all cases have at most five words, so the permutations stay small
        verify(cases, ::findSubstringBruteforce)
    }

    @Test
    fun `chunk scan solution`() {
        verify(cases, ::findSubstringHashMap)
    }

    @Test
    fun `sliding window solution`() {
        verify(cases, ::findSubstringSlidingWindow)
    }
}
