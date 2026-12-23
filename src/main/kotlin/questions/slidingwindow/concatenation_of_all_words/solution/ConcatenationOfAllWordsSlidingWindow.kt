package questions.slidingwindow.concatenation_of_all_words.solution

/*
Neighbouring start indices one word apart read almost the same words. So for every offset in 0 until w, cut s into
words and slide a window of words over them: a needed word grows the window on the right, a word that is used up
drops words from the left until it fits, and a word that isn't in words resets the window behind it (a fresh copy
of the counts). When the window holds all m words, left is an answer, and the window drops its first word.

s = "barfoothefoobarman", words = ["foo", "bar"], w = 3
offset 0: "bar", "foo" -> all words -> 0, drop "bar"; "the" isn't a word -> reset; "foo", "bar" -> 9
offset 1, 2: no window of two needed words --> [0, 9]

n: length of s
m: number of words
w: word length
T: O(n · (w + m))
S: O(m · w)

needed = how often every word is in words
for offset in 0 until w:
    window = copy of needed, found = 0, left = offset, right = offset
    while right + w <= n:
        word = s[right until right + w]
        if word isn't in needed:
            window = copy of needed, found = 0, right += w, left = right
        else if window[word] > 0:
            window[word]--, found++, right += w
            if found == m: add left, window[s[left until left + w]]++, found--, left += w
        else:
            window[s[left until left + w]]++, found--, left += w
 */

fun findSubstringSlidingWindow(s: String, words: Array<String>): List<Int> {
    if (words.isEmpty()) return emptyList()

    val wordLen = words[0].length
    val numWords = words.size
    val totalLen = wordLen * numWords
    if (s.length < totalLen) return emptyList()

    val neededWords = buildWordFrequency(words)
    val startingIndices = mutableListOf<Int>()

    for (offset in 0 until wordLen) {
        var curWords = neededWords.toMutableMap()
        var found = 0
        var left = offset
        var right = offset

        while (right <= s.length - wordLen) {
            val firstWord = s.substring(left, left + wordLen)
            val next = s.substring(right, right + wordLen)
            val candidate = curWords[next]

            if (candidate == null) {
                curWords = neededWords.toMutableMap()
                found = 0
                right += wordLen
                left = right
            } else if (candidate > 0) {
                curWords[next] = candidate - 1
                found++
                right += wordLen

                if (found == numWords) {
                    startingIndices.add(left)
                    curWords[firstWord] = curWords[firstWord]!! + 1
                    found--
                    left += wordLen
                }
            } else {
                // word exists, but this window already used enough of it: shrink from the left
                curWords[firstWord] = curWords[firstWord]!! + 1
                found--
                left += wordLen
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
