package questions.twopointer.shift_word_back

import questions.twopointer.shift_word_back.solution.shiftWordToBackBruteforce
import questions.twopointer.shift_word_back.solution.shiftWordToBackReadWrite
import kotlin.test.Test
import kotlin.test.assertEquals

class ShiftWordBackTest {

    private val cases = listOf(
        Triple("seekers", "eke", "serseke"), // example 1
        Triple("banana", "an", "banaan"), // example 2: the first matching characters belong to the word
        Triple("hello", "hello", "hello"), // example 3: the word is the whole sentence
        Triple("", "", ""), // empty sentence
        Triple("abc", "", "abc"), // empty word
        Triple("abc", "a", "bca"), // single character from the front
        Triple("abc", "c", "abc"), // already at the back
        Triple("aba", "a", "baa"), // only the first a moves
        Triple("aaaa", "aa", "aaaa"), // all characters equal
        Triple("xaxbxc", "abc", "xxxabc"), // word spread over the sentence
        Triple("I like two pointers", "like", "I  two pointerslike") // spaces stay where they are
    )

    // 10^5 characters, half of them belong to the word: skipped for the O(n · w) brute force, which would take minutes
    private val largeCase = Triple("ab".repeat(50_000), "a".repeat(50_000), "b".repeat(50_000) + "a".repeat(50_000))

    private fun verify(solution: (String, String) -> String, withLarge: Boolean = true) {
        (if (withLarge) cases + largeCase else cases).forEach { (sentence, word, expected) ->
            assertEquals(
                expected, solution(sentence, word),
                "sentence = \"${sentence.take(30)}\" (length ${sentence.length}), word = \"${word.take(30)}\""
            )
        }
    }

    @Test
    fun `starter solution`() {
        verify(::shiftWordToBack)
    }

    @Test
    fun `bruteforce solution`() {
        verify(::shiftWordToBackBruteforce, withLarge = false)
    }

    @Test
    fun `read write solution`() {
        verify(::shiftWordToBackReadWrite)
    }
}
