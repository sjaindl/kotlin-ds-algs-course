package toolbox.twopointer

/*
Converging pointers
One pointer starts at the left end, one at the right end, and they move towards each other until they meet. On sorted
input, every comparison rules out a whole row or column of pairs: if a[left] + a[right] is too big, a[right] is too
big with every remaining left as well, so right moves. The answer always stays between the two pointers, which turns
an O(n²) search over all pairs into one O(n) pass.

When to reach for it: sorted input (or input that may be sorted first), pairs or triplets with a target sum,
comparing both ends (palindromes), reversing a range in place, and "move the smaller side" problems where the lower
end limits the answer (trapping rain water: the side with the lower bar can be finalized).

Seen in:
    questions/twopointer/trapping_rain_water/solution/TrappingRainWaterTwoPointers.kt        move the smaller side
    questions/twopointer/prefix_suffix_swap/solution/PrefixSuffixSwapReverseTrick.kt         reverse a range
    toolbox/array/ReverseTrick.kt                                                            reverseRange, rotations

Kotlin: on unsorted input the pair search silently gives wrong answers; sorting first costs O(n log n) and loses the
original indices (sort pairs of value and index if you need them, or use a hash map instead).

pairWithSum([1, 3, 4, 6, 8, 11], 10):
1 + 11 = 12 too big, right--; 1 + 8 = 9 too small, left++; 3 + 8 = 11 too big; 3 + 6 = 9 too small; 4 + 6 = 10 -> (2, 3)

n: number of elements
T: O(n)
S: O(1)
 */

// indices (left, right) of two values in a sorted array that add up to target, or null if there are none
fun pairWithSum(sorted: IntArray, target: Int): Pair<Int, Int>? {
    var left = 0
    var right = sorted.size - 1

    while (left < right) {
        val sum = sorted[left] + sorted[right]
        when {
            sum == target -> return left to right
            sum < target -> left++
            else -> right--
        }
    }
    return null
}

// true if text reads the same forwards and backwards; the middle character of an odd length needs no partner
fun isPalindrome(text: String): Boolean {
    var left = 0
    var right = text.length - 1

    while (left < right) {
        if (text[left] != text[right]) return false
        left++
        right--
    }
    return true
}
