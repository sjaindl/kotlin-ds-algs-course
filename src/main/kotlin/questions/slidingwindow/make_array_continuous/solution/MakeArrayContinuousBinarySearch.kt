package questions.slidingwindow.make_array_continuous.solution

import kotlin.math.min

/*
Same idea as the brute force, but the sorted distinct values make the inner scan unnecessary: for every left value,
binary-search the last index whose value still fits into [sorted[left], sorted[left] + n - 1].

nums = [1, 2, 3, 5, 6], n = 5, sorted = [1, 2, 3, 5, 6]
left 0 (1): last value <= 5 is at index 3 -> 4 kept, 1 operation
left 1 (2): last value <= 6 is at index 4 -> 4 kept, 1 operation

n: length of nums
m: number of distinct values (m <= n)
T: O(n log n)
S: O(m)

sorted = distinct values of nums, sorted
minOps = infinity
for left in 0 until m:
    right = last index with sorted[right] <= sorted[left] + n - 1 (binary search in left until m)
    minOps = min(minOps, n - (right - left + 1))
return minOps
 */

fun minOperationsBinarySearch(nums: IntArray): Int {
    if (nums.size < 2) return 0

    val sorted = nums.distinct().sorted()
    var minOps = Int.MAX_VALUE
    val maxDiff = nums.size - 1

    fun lastIndexWithin(left: Int, target: Int): Int {
        var lo = left
        var hi = sorted.lastIndex
        var best = left - 1

        while (lo <= hi) {
            val mid = lo + (hi - lo) / 2
            if (sorted[mid] <= target) {
                best = mid
                lo = mid + 1
            } else {
                hi = mid - 1
            }
        }

        return best
    }

    for (left in sorted.indices) {
        val right = lastIndexWithin(left = left, target = sorted[left] + maxDiff)
        val kept = right - left + 1
        val ops = nums.size - kept
        minOps = min(minOps, ops)
    }

    return minOps
}
