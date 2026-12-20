package toolbox.slidingwindow

/*
Maximum window (longest valid window)
The window [left, right] grows by one element per step. When the new element makes it invalid, left moves right
until the window is valid again; only then is its length recorded. Both pointers only move forward, so every element
enters and leaves the window at most once. This works because the constraint is monotonic: if a window is valid,
every window inside it is valid too ("at most k ...").

When to reach for it: "longest subarray / substring with at most k distinct values", "longest substring without
repeating characters", "longest subarray with sum <= target" (non-negative values), "max consecutive ones with at
most k flips".

Kotlin: keep the window's state in a count map (or an IntArray when values are small) and remove a key when its count
drops to 0, otherwise map.size overcounts the distinct values. Record the length after shrinking, not before.

longestAtMostKDistinct([1, 2, 1, 2, 3], k = 2):
[1] [1, 2] [1, 2, 1] [1, 2, 1, 2] -> 4; 3 makes it 3 distinct, shrink to [2, 3] -> answer 4

n: number of elements
T: O(n)
S: O(k) (the count map holds at most k + 1 values)
 */

// length of the longest subarray with at most k distinct values
fun longestAtMostKDistinct(nums: IntArray, k: Int): Int {
    var longest = Integer.MIN_VALUE

    var left = 0
    var right = 0

    val frequencies = mutableMapOf<Int, Int>()

    while (right < nums.size) {
        val canGrow = frequencies.size < k || nums[right] in frequencies.keys

        if (canGrow) {
            val count = frequencies[nums[right]] ?: 0
            frequencies[nums[right]] = count + 1

            right++

            longest = maxOf(longest, right - left)
        } else {
            val count = frequencies[nums[left]] ?: 0
            if (count < 2) {
                frequencies.remove(nums[left])
            } else {
                frequencies[nums[left]] = count - 1
            }

            left++
        }
    }

    return longest
}
