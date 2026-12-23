package questions.slidingwindow.shortest_all_letters.solution

/*
A minimum window over string. frequencies holds how many of each letter of sub the window [left, right) still
needs (negative: more than needed), and finishedLetters counts the letters whose need is met. While some letter is
unfinished the window must grow; once all are finished, the window is valid: record its length, then shrink to try a
shorter one. Both pointers only move forward.

string = "bananas", sub = "nna", needs: n 2, a 1
grow "b", "ba" (a done), "ban", "bana", "banan" (n done) -> valid, record 5
shrink to "anan", record 4; shrink to "nan", record 3; shrink to "an" (an n missing again)
grow "ana", "anas" -> end of string reached -> 3

n: length of string, m: length of sub
T: O(n + m) (each index enters and leaves the window once)
S: O(1) (at most 26 letters in frequencies)

frequencies = letter counts of sub, finished = 0
left = 0, right = 0, shortest = infinity
loop:
    if finished < number of distinct letters in sub:   // must grow
        if right == n: break
        letter = string[right]; if needed: need--, finished++ when it hits 0
        right++
    else:                                              // valid: record, then shrink
        shortest = min(shortest, right - left)
        letter = string[left]; if needed: finished-- when it was 0, need++
        left++
return -1 if shortest is infinity, else shortest
 */

fun shortestAllLettersSlidingWindow(string: String, sub: String): Int {
    var left = 0
    var right = 0
    var shortestLength = Int.MAX_VALUE

    var finishedLetters = 0

    val frequencies = mutableMapOf<Char, Int>()
    sub.forEach { char ->
        frequencies[char] = (frequencies[char] ?: 0) + 1
    }

    while (true) {
        val mustGrow = finishedLetters < frequencies.size

        if (mustGrow) {
            if (right == string.length) break // can't grow anymore

            val count = frequencies[string[right]]
            if (count != null) { // searched char
                if (count == 1) finishedLetters++
                frequencies[string[right]] = count - 1
            }

            right++
        } else {
            shortestLength = minOf(shortestLength, right - left)

            val count = frequencies[string[left]]
            if (count != null) { // searched char
                if (count == 0) finishedLetters--
                frequencies[string[left]] = count + 1
            }
            left++
        }
    }

    return if (shortestLength == Int.MAX_VALUE) -1 else shortestLength
}
