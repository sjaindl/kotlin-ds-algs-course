package questions.slidingwindow.make_array_continuous.solution

/*
When left moves to a larger value, the interval [sorted[left], sorted[left] + n - 1] moves right as well, so the
last value that fits never moves back. That's a maximum window over the sorted distinct values: grow while the next
value still fits, otherwise move left on. The window [left, right) keeps right - left values, the other
n - (right - left) are replaced, so the most kept values give the fewest operations.

nums = [1, 2, 3, 5, 6], n = 5, sorted = [1, 2, 3, 5, 6]
grow 1, 2, 3, 5 (all <= 1 + 4) -> keeps 4
6 > 1 + 4: move left to 2
grow 6 (<= 2 + 4)              -> keeps 4 (2, 3, 5, 6), right at the end
-> 5 - 4 = 1 operation

n: length of nums
m: number of distinct values (m <= n)
T: O(n log n)
S: O(m)

sorted = distinct values of nums, sorted
left = 0, right = 0, mostKept = 0
while right < m:
    if sorted[right] - sorted[left] <= n - 1:   // can grow
        right++
        mostKept = max(mostKept, right - left)
    else:
        left++
return n - mostKept
 */

fun minOperationsSlidingWindow(nums: IntArray): Int {
    if (nums.size < 2) return 0

    val sorted = nums.distinct().sorted()
    val maxDiff = nums.size - 1

    var left = 0
    var right = 0
    var mostKept = 0

    while (right < sorted.size) {
        val canGrow = sorted[right] - sorted[left] <= maxDiff

        if (canGrow) {
            right++
            mostKept = maxOf(mostKept, right - left)
        } else {
            left++
        }
    }

    return nums.size - mostKept
}
