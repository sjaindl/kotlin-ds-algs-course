package toolbox.slidingwindow

/*
Minimum window (shortest valid window)
The window [left, right] grows until it becomes valid. Then, while it stays valid, its length is recorded and left
moves right to try a shorter one. Like the maximum window, both pointers only move forward. It works because the
constraint is monotonic the other way round: if a window is valid, every window containing it is valid too
("at least k ...").

When to reach for it: "shortest subarray / substring with at least k distinct values", "minimum size subarray with
sum >= target" (non-negative values), "minimum window substring that contains all characters of t".

Seen in:
    questions/slidingwindow/shortest_all_letters/solution/ShortestAllLettersSlidingWindow.kt    letters of sub still needed
    questions/slidingwindow/smallest_range_k_lists/solution/SmallestRangeKListsSlidingWindow.kt    k distinct list ids over merged values

Kotlin: record inside the shrink loop, while the window is still valid. Start with Int.MAX_VALUE and return -1 if it
never changed, so "no valid window" isn't mistaken for a length.

shortestAtLeastKDistinct([1, 2, 1, 3, 4], k = 3):
[1, 2, 1, 3] valid -> 4, shrink to [2, 1, 3] valid -> 3, shrink to [1, 3] invalid; add 4: [1, 3, 4] -> 3, answer 3

n: number of elements
T: O(n)
S: O(n) (the count map holds every distinct value of the window)
 */

// length of the shortest subarray with at least k distinct values, or -1 if there is none
fun shortestAtLeastKDistinct(nums: IntArray, k: Int): Int {
    var shortest = Integer.MAX_VALUE

    val frequencies = mutableMapOf<Int, Int>()

    var left = 0
    var right = 0

    while (true) {
        val mustGrow = k > frequencies.size

        if (mustGrow) {
            if (right == nums.size) break // cannot grow anymore

            val count = frequencies[nums[right]] ?: 0
            frequencies[nums[right]] = count + 1

            right++
        } else {
            shortest = minOf(shortest, right - left)

            val count = frequencies[nums[left]] ?: 0
            if (count < 2) frequencies.remove(nums[left])
            else frequencies[nums[left]] = count - 1

            left++
        }
    }

    return if (shortest == Integer.MAX_VALUE) -1 else shortest
}
