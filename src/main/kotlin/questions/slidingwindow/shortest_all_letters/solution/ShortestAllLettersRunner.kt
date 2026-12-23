package questions.slidingwindow.shortest_all_letters.solution

private val examples = listOf(
    Triple("bananas", "nab", 3),
    Triple("bananas", "nna", 3),
    Triple("bananas", "bb", -1)
)

private val approaches = listOf<Pair<String, (String, String) -> Int>>(
    "BruteForce" to ::shortestAllLettersBruteForce,
    "SlidingWindow" to ::shortestAllLettersSlidingWindow
)

fun main() {
    examples.forEach { (string, sub, expected) ->
        println("Input:         string = \"$string\", sub = \"$sub\"")
        println("Expected:      $expected")

        approaches.forEach { (name, solution) ->
            val result = runCatching {
                solution(string, sub).toString()
            }.getOrElse {
                if (it is NotImplementedError) "not implemented yet" else throw it
            }
            println("${"$name:".padEnd(15)}$result")
        }

        println()
    }
}
