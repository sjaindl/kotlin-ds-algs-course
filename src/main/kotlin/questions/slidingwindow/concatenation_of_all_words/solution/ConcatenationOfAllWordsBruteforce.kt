package questions.slidingwindow.concatenation_of_all_words.solution

/*
Build every distinct concatenation of the words (each order once, duplicate words included) into a set. Then compare
the substring of length m · w at every start index of s with that set.

s = "barfoothefoobarman", words = ["foo", "bar"]
concatenations = {"foobar", "barfoo"}
start 0: "barfoo" is in the set, start 9: "foobar" is in the set --> [0, 9]

n: length of s
m: number of words
w: word length
T: O(m! · m · w + n · m · w)
S: O(m! · m · w)

counts = how often every word is in words
build(prefix):
    if length of prefix == m · w: add prefix to concatenations, return
    for every word with counts[word] > 0:
        counts[word]--, build(prefix + word), counts[word]++
build("")
return every start in 0..n - m · w with s[start until start + m · w] in concatenations
 */

fun findSubstringBruteforce(s: String, words: Array<String>): List<Int> {
    if (words.isEmpty()) return emptyList()

    val totalLen = words.sumOf { word ->
        word.length
    }
    if (s.length < totalLen) return emptyList()

    val counts = mutableMapOf<String, Int>()
    words.forEach { word ->
        counts[word] = (counts[word] ?: 0) + 1
    }
    val permutations = mutableSetOf<String>()
    val builder = StringBuilder()

    fun buildPermutations() {
        if (builder.length == totalLen) {
            permutations.add(builder.toString())
            return
        }

        counts.keys.forEach { word ->
            val remaining = counts[word] ?: 0
            if (remaining > 0) {
                counts[word] = remaining - 1
                builder.append(word)
                buildPermutations()
                builder.delete(builder.length - word.length, builder.length)
                counts[word] = remaining
            }
        }
    }

    buildPermutations()

    val output = mutableListOf<Int>()
    for (index in 0..(s.length - totalLen)) {
        val sub = s.substring(index, index + totalLen)
        if (sub in permutations) {
            output.add(index)
        }
    }

    return output
}

