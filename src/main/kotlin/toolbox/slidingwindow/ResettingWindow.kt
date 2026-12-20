package toolbox.slidingwindow

/*
Resetting window
Some windows can't be repaired by moving left one step at a time: a single element (or state) breaks every window that
contains it. Then the window is thrown away and restarts right after the break, so left jumps straight to right + 1
(or the running state is reset). Every element is still looked at once.

When to reach for it: "longest run of elements that all satisfy X" (max consecutive ones, longest run without a
zero), longest strictly increasing contiguous run, maximum subarray sum (Kadane: a negative running sum can only hurt
what follows, so start over).

Kotlin: the last run ends at the end of the array, not at a break, so compare once more after the loop or record on
every step. For Kadane, sum into a Long and start from nums[0], so an all-negative array returns its largest value,
not 0.

longestRun([1, 1, 0, 1, 1, 1], keep = { it == 1 }): run 2, reset at 0, run 3 -> 3
maxSubarraySum([-2, 1, -3, 4, -1, 2, 1, -5, 4]): reset at 1 and at 4, then 4 - 1 + 2 + 1 = 6 -> 6

n: number of elements
T: O(n)
S: O(1)
 */

// length of the longest run of consecutive elements that all satisfy keep, 0 if there is none
fun longestRun(nums: IntArray, keep: (Int) -> Boolean): Int {
    var longest = 0

    var left = 0
    var right = 0

    while (right < nums.size) { // while we can grow the window
        val canGrow = keep(nums[right])
        if (canGrow) {
            // if window is still valid with one more element: Grow & update result
            right++
            longest = maxOf(longest, right - left)
        } else {
            // reset window & data structures past problematic point
            left = right + 1
            right++
        }
    }

    return longest
}

// largest sum of a non-empty subarray (Kadane), nums is not empty
fun maxSubarraySum(nums: IntArray): Long {
    var runningSum = 0L
    var maxSum = nums.max().toLong()

    var right = 0

    while (right < nums.size) { // while we can grow the window
        runningSum += nums[right]
        val canGrow = runningSum >= 0

        if (canGrow) {
            // if window is still valid with one more element: Grow & update result
            maxSum = maxOf(maxSum, runningSum)
            right++
        } else {
            // reset window & data structures past problematic point
            right++
            runningSum = 0
        }
    }

    return maxSum
}
