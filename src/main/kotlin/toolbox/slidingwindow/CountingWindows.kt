package toolbox.slidingwindow

/*
Counting windows: at most, at least and exactly k
At most k: for every right, shrink like the maximum window; then every window ending at right that starts in
[left, right] is valid, so add right - left + 1. At least k is the complement: all n * (n + 1) / 2 subarrays minus
those with at most k - 1. Exactly k can't be slid directly (adding an element can break it, removing one can too),
but it is the difference of two monotonic counts: exactly(k) = atMost(k) - atMost(k - 1).

When to reach for it: "number of subarrays with exactly k distinct values / k odd numbers / sum equal to goal
(binary array)", "number of substrings containing all three characters", "count subarrays with at most k ...".

Kotlin: n = 10^5 gives up to n * (n + 1) / 2 ≈ 5 * 10^9 subarrays, more than Int.MAX_VALUE, so count in a Long.
atMost(0) would never let the window grow, so atLeast and exactly don't call it: atLeast(k <= 1) is all subarrays,
and exactly(1) is atMost(1).

nums = [1, 2, 1, 2, 3], k = 2:
atMost(2) = 1 + 2 + 3 + 4 + 2 = 12, atMost(1) = 5 (single elements) -> exactly(2) = 12 - 5 = 7
atLeast(2) = 15 (all subarrays) - atMost(1) = 15 - 5 = 10

n: number of elements
T: O(n)
S: O(n) (the count map)
 */

// number of subarrays with at most k distinct values
fun countAtMostKDistinct(nums: IntArray, k: Int): Long {
    var totalCount = 0L
    val frequencies = mutableMapOf<Int, Int>()

    var left = 0
    var right = 0

    while (right < nums.size) {
        val canGrow = frequencies.size < k || nums[right] in frequencies.keys
        if (canGrow) {
            val count = frequencies[nums[right]] ?: 0
            frequencies[nums[right]] = count + 1

            right++
            totalCount += right - left
        } else {
            val count = frequencies[nums[left]] ?: 0
            if (count < 2) frequencies.remove(nums[left])
            else frequencies[nums[left]] = count - 1

            left++
        }
    }

    return totalCount
}

// number of subarrays with at least k distinct values
fun countAtLeastKDistinct(nums: IntArray, k: Int): Long {
    val allElements = nums.size.toLong() * (nums.size + 1) / 2

    if (k < 2) return allElements

    val invalidElements = countAtMostKDistinct(nums = nums, k = k - 1)

    return allElements - invalidElements
}

// number of subarrays with exactly k distinct values
fun countExactlyKDistinct(nums: IntArray, k: Int): Long {
    if (k == 0) return 0
    if (k == 1) return countAtMostKDistinct(nums = nums, k = k)

    return countAtMostKDistinct(nums = nums, k = k) - countAtMostKDistinct(nums = nums, k = k - 1)
}
