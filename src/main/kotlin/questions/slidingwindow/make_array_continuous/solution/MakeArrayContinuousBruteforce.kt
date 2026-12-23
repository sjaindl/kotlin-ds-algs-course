package questions.slidingwindow.make_array_continuous.solution

import kotlin.math.min

/*
A continuous array is the interval [x, x + n - 1]. Every value of nums that already lies in it can stay, all others
are replaced. Duplicates can never stay twice, so work on the sorted distinct values: for every left value, scan to
the right and count how many values still fit into [sorted[left], sorted[left] + n - 1].

nums = [1, 2, 3, 5, 6], n = 5, sorted = [1, 2, 3, 5, 6]
left 1: interval [1, 5] keeps 1, 2, 3, 5 -> 4 kept, 5 - 4 = 1 operation

n: length of nums
m: number of distinct values (m <= n)
T: O(n log n + m²)
S: O(m)

sorted = distinct values of nums, sorted
minOps = infinity
for left in 0 until m:
    kept = 0
    for right in left until m:
        if sorted[right] > sorted[left] + n - 1: break
        kept++
    minOps = min(minOps, n - kept)
return minOps
 */

fun minOperationsBruteforce(nums: IntArray): Int {
    if (nums.size < 2) return 0

    val sorted = nums.distinct().sorted()
    val maxDiff = nums.size - 1
    var minOps = Int.MAX_VALUE

    for (left in sorted.indices) {
        val maxAllowed = sorted[left] + maxDiff
        var kept = 0

        for (right in left until sorted.size) {
            if (sorted[right] <= maxAllowed) {
                kept++
            } else {
                break
            }
        }

        val ops = nums.size - kept
        minOps = min(minOps, ops)
    }

    return minOps
}
