package questions.twopointer.circular_array_loop.solution

/*
Start a walk from every index and remember the visited indices in a set. Stop as soon as the direction changes or an
index jumps to itself: such a walk can't be part of a valid cycle. If the walk reaches an index it has already
visited, it closed a cycle in one direction, and it's longer than 1 because self-loops were stopped before.

nums = [2, -1, 1, 2, 2]
start 0 (forward): 0 -> 2 -> 3 -> 0, already visited --> true

n: number of elements
T: O(n²) (a walk of up to n steps from each of the n indices)
S: O(n) (the visited set)

for each start index:
    visited = empty set, current = start
    while current not in visited:
        if nums[current] has another sign than nums[start]: try the next start
        add current to visited
        next = (current + nums[current]) mod n
        if next == current: try the next start (self-loop)
        current = next
    return true
return false
 */

fun circularArrayLoopBruteforce(nums: IntArray): Boolean {
    nums.indices.forEach { index ->
        val checked = mutableSetOf<Int>()
        var current = index

        val isPositive = nums[index] > 0

        while (current !in checked) {
            if (nums[current] > 0 && !isPositive || nums[current] < 0 && isPositive) return@forEach

            checked.add(current)
            val next = (current + nums[current]).mod(nums.size)
            if (current == next) {
                // self-loops are not allowed
                return@forEach
            }
            current = next
        }

        if (checked.size > 1) return true
    }

    return false
}
