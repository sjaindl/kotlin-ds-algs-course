package questions.twopointer.shift_word_back.solution

private val examples = listOf(
    Triple("seekers", "eke", "serseke"),
    Triple("banana", "an", "banaan"),
    Triple("hello", "hello", "hello")
)

private val approaches = listOf<Pair<String, (String, String) -> String>>(
    "Bruteforce" to ::shiftWordToBackBruteforce,
    "ReadWrite" to ::shiftWordToBackReadWrite
)

fun main() {
    examples.forEach { (sentence, word, expected) ->
        println("Input:       \"$sentence\", word = \"$word\"")
        println("Expected:    \"$expected\"")

        approaches.forEach { (name, solution) ->
            val result = runCatching {
                "\"${solution(sentence, word)}\""
            }.getOrElse {
                if (it is NotImplementedError) "not implemented yet" else throw it
            }
            println("${"$name:".padEnd(13)}$result")
        }

        println()
    }
}
