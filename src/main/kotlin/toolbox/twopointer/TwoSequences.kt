package toolbox.twopointer

/*
One pointer per sequence
With two sorted sequences, or two strings compared in order, keep one pointer in each. Every step looks at the two
current elements and moves at least one pointer forward, so the whole walk is O(n + m). Merge: the smaller head goes
next. Intersect: equal heads are kept, otherwise the smaller one can't match anything left and is dropped. Subsequence:
the pointer in t always moves, the one in s only on a match.

When to reach for it: two sorted inputs (merge, intersect, difference), "is s a subsequence of t", matching the
characters of a word in order while walking through a text.

Seen in:
    questions/twopointer/shift_word_back/solution/ShiftWordBackReadWrite.kt     wordIndex matches the word in order
    lectures/two_pointers/04_two_sequences.md                                  merge, intersect, is subsequence

Kotlin: a.toSet() intersect b.toSet() works on unsorted input, but drops duplicates and needs O(n) space.
Don't forget the leftover tail after a merge loop: one of the two sequences still has elements.

mergeSorted([1, 4, 7], [2, 3, 8, 9]) -> [1, 2, 3, 4, 7, 8, 9]
intersectSorted([1, 2, 2, 3, 5], [2, 2, 4, 5]) -> [2, 2, 5]
isSubsequence("ace", "abcde") -> true, isSubsequence("aec", "abcde") -> false

n, m: lengths of the two sequences
T: O(n + m)
S: O(1) besides the result
 */

// one sorted list with all elements of a and b; on ties a comes first (stable)
fun mergeSorted(a: IntArray, b: IntArray): List<Int> {
    val out = ArrayList<Int>(a.size + b.size)
    var i = 0
    var j = 0

    while (i < a.size && j < b.size) {
        out.add(if (a[i] <= b[j]) a[i++] else b[j++])
    }
    while (i < a.size) {
        out.add(a[i++])
    }
    while (j < b.size) {
        out.add(b[j++])
    }
    return out
}

// the values both sorted arrays have in common, duplicates as often as they appear in both
fun intersectSorted(a: IntArray, b: IntArray): List<Int> {
    val out = ArrayList<Int>()
    var i = 0
    var j = 0

    while (i < a.size && j < b.size) {
        when {
            a[i] == b[j] -> {
                out.add(a[i])
                i++
                j++
            }
            a[i] < b[j] -> i++
            else -> j++
        }
    }
    return out
}

// true if the characters of s appear in t in the same order, gaps allowed
fun isSubsequence(s: String, t: String): Boolean {
    var i = 0
    for (c in t) {
        if (i < s.length && s[i] == c) {
            i++
        }
    }
    return i == s.length
}
