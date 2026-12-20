package toolbox.slidingwindow

/*
Fixed length window
A window of exactly k elements slides one step to the right: nums[right] enters, nums[right - k] leaves. The window's
state (a sum, a count map, a frequency array) is updated in O(1) per step instead of being recomputed from scratch in
O(k), which turns O(n * k) into O(n).

When to reach for it: "every subarray / substring of length k", maximum average of k consecutive values, anagrams /
permutations of a pattern in a text (window length = pattern length), counting windows with some property.

Kotlin: sums of k Int values can overflow, so sum into a Long. The first full window ends at right = k - 1; record
only from there on.

maxWindowSum([1, 4, 2, 10, 23, 3, 1, 0, 20], k = 4):
1 + 4 + 2 + 10 = 17; +23 -1 = 39; +3 -4 = 38; +1 -2 = 37; +0 -10 = 27; +20 -23 = 24 -> 39

n: number of elements
T: O(n)
S: O(1)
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
