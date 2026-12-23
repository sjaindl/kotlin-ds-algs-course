package questions.slidingwindow.concatenation_of_all_words.solution

/*
The words all have the same length w, so from every start index, read s word by word and check each word off a
fresh copy of the word counts. Stop at the first word that isn't needed (any more). When all m words are checked
off, the start index is an answer.

s = "barfoothefoobarman", words = ["foo", "bar"]
start 0: "bar", "foo" -> both checked off -> 0
start 3: "foo", then "the" isn't a word -> stop
start 9: "foo", "bar" -> 9 --> [0, 9]

n: length of s
m: number of words
w: word length
T: O(n · m · w)
S: O(m · w)

needed = how often every word is in words
for start in 0..n - m · w:
    remaining = copy of needed, found = 0, index = start
    while index + w <= n:
        word = s[index until index + w]
        if remaining[word] is missing or 0: break
        remaining[word]--, found++, index += w
        if found == m: add start, break
 */

fun findSubstringHashMap(s: String, words: Array<String>): List<Int> {
    if (words.isEmpty()) return emptyList()

    val wordLen = words[0].length
    val totalLen = wordLen * words.size
    if (s.length < totalLen) return emptyList()

    val neededWords = buildWordFrequency(words)
    val startingIndices = mutableListOf<Int>()
    val lastStart = s.length - totalLen

    for (startIndex in 0..lastStart) {
        var curIndex = startIndex
        val curWords = neededWords.toMutableMap()
        var found = 0

        while (curIndex <= s.length - wordLen) {
            val next = s.substring(curIndex, curIndex + wordLen)
            val candidate = curWords[next]

            if (candidate != null && candidate > 0) {
                curWords[next] = candidate - 1
                found++
                curIndex += wordLen

                if (found == words.size) {
                    startingIndices.add(startIndex)
                    break
                }
            } else {
                break
            }
        }
    }

    return startingIndices
}

// how often each word is needed, e.g. ["foo", "bar", "foo"] -> {foo=2, bar=1}
private fun buildWordFrequency(words: Array<String>): Map<String, Int> {
    val frequency = mutableMapOf<String, Int>()
    words.forEach { word ->
        frequency[word] = (frequency[word] ?: 0) + 1
    }
    return frequency
}
