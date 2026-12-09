package questions.twopointer.circular_array_loop.solution

/*
Every index has exactly one next index, so every walk ends in a cycle. Floyd's fast and slow pointers find an index
on that cycle in O(1) space. Then one more round over the cycle checks the rules: no self-loop, and all elements in
the same direction. If the cycle is invalid, every index on the walk leads to the same invalid cycle, so they are set
to 0 and skipped from then on. A walk that reaches a 0 ends in a self-loop there, which is rejected.

nums = [1, -1, 5, 1, 4]
start 0: slow and fast meet at 0, cycle 0 -> 1 -> 0 changes direction: invalid, set 0 and 1 to 0
start 2: 2 -> 2 is a self-loop (5 mod 5 = 0): invalid, set 2 to 0
start 3: slow and fast meet on 3 -> 4 -> 3, both forward --> true

n: number of elements
T: O(n) (every index is walked a constant number of times before it is set to 0)
S: O(1) (modifies nums)

for each index with nums[index] != 0:
    slow = next(index), fast = next(next(index))
    while slow != fast: slow = next(slow), fast = next(next(fast))
    if the cycle through slow has length > 1 and one direction: return true
    set every index on the walk from index to 0
return false
 */

fun circularArrayLoopFastSlow(nums: IntArray): Boolean {

    fun next(index: Int): Int {
        return (index + nums[index]).mod(nums.size)
    }

    fun findCycle(index: Int): Int {
        var slow = next(index)
        var fast = next(next(index))

        while (slow != fast) {
            slow = next(slow)
            fast = next(next(fast))
        }

        return slow
    }

    fun isValid(start: Int): Boolean {
        var current = start
        var valid = true
        if (current == next(current)) {
            // self loop, not allowed
            valid = false
        } else {
            val startNodePositive = nums[current] > 0
            current = next(current)
            while (current != start) {
                val nextNodePositive = nums[current] > 0
                if (nextNodePositive != startNodePositive) {
                    valid = false
                    break
                }
                current = next(current)
            }
        }

        return valid
    }

    fun setChecked(start: Int) {
        var cur = start
        while (nums[cur] != 0) {
            val next = next(cur)
            nums[cur] = 0
            cur = next
        }
    }

    nums.indices.forEach { index ->
        if (nums[index] == 0) return@forEach // already checked

        // step 1: find cycle
        val slow = findCycle(index)

        // step 2: check validity
        val valid = isValid(slow)
        if (valid) return true

        // step 3: set elements checked
        setChecked(index)
    }

    return false
}
