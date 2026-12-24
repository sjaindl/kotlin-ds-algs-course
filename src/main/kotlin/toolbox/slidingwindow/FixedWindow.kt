package toolbox.slidingwindow

/*
Fixed length window
A window of exactly k elements slides one step to the right: nums[right] enters, nums[right - k] leaves. The window's
state (a sum, a count map, a frequency array) is updated in O(1) per step instead of being recomputed from scratch in
O(k), which turns O(n * k) into O(n).

When to reach for it: "every subarray / substring of length k", maximum average of k consecutive values, anagrams /
permutations of a pattern in a text (window length = pattern length), counting windows with some property.

Seen in:
    questions/slidingwindow/concatenation_of_all_words/solution/ConcatenationOfAllWordsSlidingWindow.kt    words as tokens

Fixed-length tokens: when the window holds words of length w instead of characters, a match can only start at
offset, offset + w, offset + 2w, ... Run one window per offset in 0 until w and move it by w, so every window sees
whole words. Stepping by one character would cut words in half.

Kotlin: sums of k Int values can overflow, so sum into a Long. The first full window ends at right = k - 1; record
only from there on. For a frequency match, count how many letters match (matches == 26) instead of comparing two
arrays per step: == on IntArrays compares references, and contentEquals costs O(26) every time.

maxWindowSum([1, 4, 2, 10, 23, 3, 1, 0, 20], k = 4):
1 + 4 + 2 + 10 = 17; +23 -1 = 39; +3 -4 = 38; +1 -2 = 37; +0 -10 = 27; +20 -23 = 24 -> 39
anagramStarts("cbaebabacd", "abc"): "cba" at 0, "bac" at 6 -> [0, 6]

n: number of elements
T: O(n)
S: O(1) (26 counts for lowercase letters)
 */

// largest sum of k consecutive elements, 1 <= k <= nums.size
fun maxWindowSum(nums: IntArray, k: Int): Long {
    var maxSum = Integer.MIN_VALUE.toLong()
    var currentSum = 0L

    var left = 0
    var right = 0

    while (right < nums.size) {
        // grow the window
        currentSum += nums[right]
        right++

        if (right - left == k) { // window has correct length
            maxSum = maxOf(maxSum, currentSum) // update cur best

            // shrink the window
            currentSum -= nums[left]
            left++
        }
    }

    return maxSum
}

// start indices of all anagrams of p in s, both lowercase letters only
fun anagramStarts(s: String, p: String): List<Int> {
    val starts = mutableListOf<Int>()
    if (p.isEmpty() || p.length > s.length) return starts

    // missing[c] > 0: the window still needs c, < 0: the window has too many c
    val missing = IntArray(26)
    p.forEach { missing[it - 'a']++ }
    var matches = missing.count { it == 0 }

    var left = 0
    var right = 0

    while (right < s.length) {
        // grow the window: one c less is missing
        val entering = s[right] - 'a'
        if (missing[entering] == 0) matches--
        missing[entering]--
        if (missing[entering] == 0) matches++
        right++

        if (right - left == p.length) { // window has correct length
            if (matches == 26) starts.add(left)

            // shrink the window: one c more is missing
            val leaving = s[left] - 'a'
            if (missing[leaving] == 0) matches--
            missing[leaving]++
            if (missing[leaving] == 0) matches++
            left++
        }
    }

    return starts
}
