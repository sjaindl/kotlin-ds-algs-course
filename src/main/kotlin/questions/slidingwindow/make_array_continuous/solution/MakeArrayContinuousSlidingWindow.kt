package questions.slidingwindow.make_array_continuous.solution

import kotlin.math.min

/*
When left moves to a larger value, the interval [sorted[left], sorted[left] + n - 1] moves right as well, so the
last value that fits never moves back. One right pointer that only moves forward replaces the inner scan: a maximum
window over the sorted distinct values, where right - left values are kept and the other n - (right - left) replaced.

nums = [1, 2, 3, 5, 6], n = 5, sorted = [1, 2, 3, 5, 6]
left 0 (1): right moves to 4 (6 > 1 + 4) -> keeps 1, 2, 3, 5 -> 1 operation
left 1 (2): right moves to 5 (end)       -> keeps 2, 3, 5, 6 -> 1 operation

n: length of nums
m: number of distinct values (m <= n)
T: O(n log n)
S: O(m)

sorted = distinct values of nums, sorted
right = 0, minOps = infinity
for left in 0 until m:
    while right < m and sorted[right] - sorted[left] <= n - 1:
        right++
    minOps = min(minOps, n - (right - left))
return minOps
 */

fun minOperationsSlidingWindow(nums: IntArray): Int {
    if (nums.size < 2) return 0

    val sorted = nums.distinct().sorted()
    val maxDiff = nums.size - 1

    var left = 0
    var right = 0
    var minOps = Int.MAX_VALUE

    while (left < sorted.size) {
        while (right < sorted.size && sorted[right] - sorted[left] <= maxDiff) {
            right++
        }
        minOps = min(minOps, nums.size - (right - left))
        left++
    }

    return minOps
}
