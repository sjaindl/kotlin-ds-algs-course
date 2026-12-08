package questions.twopointer.prefix_suffix_swap.solution

private val examples = listOf(
    "twopointr" to "pointrtwo",
    "123456789" to "456789123",
    "xyz" to "yzx"
)

private val approaches = listOf<Pair<String, (String) -> String>>(
    "Bruteforce" to ::prefixSuffixSwapBruteforce,
    "ThreeWay" to ::prefixSuffixSwapThreeWay,
    "ReverseTrick" to ::prefixSuffixSwapReverseTrick
)

fun main() {
    examples.forEach { (text, expected) ->
        println("Input:         \"$text\"")
        println("Expected:      \"$expected\"")

        approaches.forEach { (name, solution) ->
            val result = runCatching {
                "\"${solution(text)}\""
            }.getOrElse {
                if (it is NotImplementedError) "not implemented yet" else throw it
            }
            println("${"$name:".padEnd(15)}$result")
        }

        println()
    }
}
