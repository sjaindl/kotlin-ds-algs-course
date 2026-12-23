package questions.slidingwindow.concatenation_of_all_words.solution

private data class Case(val s: String, val words: Array<String>, val expected: List<Int>)

private val examples = listOf(
    Case("barfoothefoobarman", arrayOf("foo", "bar"), listOf(0, 9)),
    Case("wordgoodgoodgoodbestword", arrayOf("word", "good", "best", "word"), emptyList()),
    Case("barfoofoobarthefoobarman", arrayOf("bar", "foo", "the"), listOf(6, 9, 12))
)

private val approaches = listOf<Pair<String, (String, Array<String>) -> List<Int>>>(
    "Bruteforce" to ::findSubstringBruteforce,
    "ChunkScan" to ::findSubstringHashMap,
    "SlidingWindow" to ::findSubstringSlidingWindow
)

fun main() {
    examples.forEach { (s, words, expected) ->
        println("Input s:       $s")
        println("Input words:   ${words.contentToString()}")
        println("Expected:      $expected")

        approaches.forEach { (name, solution) ->
            val result = runCatching {
                solution(s, words.copyOf()).sorted().toString()
            }.getOrElse {
                if (it is NotImplementedError) "not implemented yet" else throw it
            }
            println("${"$name:".padEnd(15)}$result")
        }

        println()
    }
}

