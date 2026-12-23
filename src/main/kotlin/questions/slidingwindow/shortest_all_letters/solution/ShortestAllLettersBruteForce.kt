package questions.slidingwindow.shortest_all_letters.solution

/*
Check every substring: for each start index from and end index to, count the letters of sub that the substring
still misses. The substring is valid when nothing is missing, and the shortest valid one is the answer.

string = "bananas", sub = "nna"
from 0: "b", "ba", "ban", "bana" miss an n, "banan" valid -> 5
from 1: "an" ... "anan" valid -> 4
from 2: "n", "na" miss an n, "nan" valid -> 3
from 3 to 6: every substring misses an n
-> 3

n: length of string, m: length of sub
T: O(n² · (n + m)) (n² substrings, each copied and counted)
S: O(n + m) (substring copy and the counts of sub)

shortest = infinity
for from in 0 until n:
    for to in from until n:
        if substring(from..to) contains every letter of sub, as often as sub:
            shortest = min(shortest, to - from + 1)
return -1 if shortest is infinity, else shortest
 */

fun shortestAllLettersBruteForce(string: String, sub: String): Int {
    var shortestLength = Int.MAX_VALUE

    for (from in string.indices) {
        for (to in from until string.length) {
            val substring = string.substring(from, to + 1)
            if (isValid(string = substring, pattern = sub)) {
                shortestLength = minOf(shortestLength, substring.length)
            }
        }
    }

    return if (shortestLength == Int.MAX_VALUE) -1 else shortestLength
}

private fun isValid(string: String, pattern: String): Boolean {
    if (string.length < pattern.length) return false

    val frequencies = hashMapOf<Char, Int>()
    pattern.forEach { char ->
        frequencies[char] = (frequencies[char] ?: 0) + 1
    }

    string.forEach { char ->
        val count = frequencies[char] ?: 0
        if (count == 1) frequencies.remove(char)
        else if (count > 1) frequencies[char] = count - 1
    }

    return frequencies.isEmpty()
}
