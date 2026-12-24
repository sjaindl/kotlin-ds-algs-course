package questions.slidingwindow.smallest_range_k_lists.solution

/*
One pointer per list, all at the first value: together they cover every list, from their smallest to their largest
value. Moving any other pointer can only make the range wider, so always move the pointer at the smallest value that
can still move, and keep the best range seen. Every step rescans all k pointers.

nums = [[4, 10, 15, 24, 26], [0, 9, 12, 20], [5, 18, 22, 30]]
pointers at 4, 0, 5   -> [0, 5], move 0
pointers at 4, 9, 5   -> [4, 9], move 4
...
pointers at 24, 20, 22 -> [20, 24], width 4 --> [20, 24]

n: total number of values in all lists
k: number of lists
T: O(n · k)
S: O(k)

indices = k zeros
best = [min, max] of the values at indices
while some pointer can still move:
    i = list with the smallest value at indices[i] among those that can still move
    indices[i]++
    current = [min, max] of the values at indices
    if current is narrower than best, or equally wide and starts earlier: best = current
return best
 */

fun smallestRangeMinPointer(nums: List<List<Int>>): IntArray {
    if (nums.isEmpty()) return intArrayOf()

    val indices = IntArray(nums.size)

    fun currentRange(): IntArray {
        var min = Int.MAX_VALUE
        var max = Int.MIN_VALUE
        for (i in nums.indices) {
            val v = nums[i][indices[i]]
            min = minOf(min, v)
            max = maxOf(max, v)
        }
        return intArrayOf(min, max)
    }

    fun shouldReplace(cur: IntArray, best: IntArray): Boolean {
        val curWidth = cur[1] - cur[0]
        val bestWidth = best[1] - best[0]
        return curWidth < bestWidth || (curWidth == bestWidth && cur[0] < best[0])
    }

    fun advanceMinPointer(): Boolean {
        var minListIndex = -1

        for (i in nums.indices) {
            val idx = indices[i]
            if (idx >= nums[i].size - 1) continue
            if (minListIndex == -1 || nums[i][idx] < nums[minListIndex][indices[minListIndex]]) {
                minListIndex = i
            }
        }

        if (minListIndex == -1) return false
        indices[minListIndex]++
        return true
    }

    var best = currentRange()
    var canAdvance = advanceMinPointer()

    while (canAdvance) {
        val cur = currentRange()
        if (shouldReplace(cur, best)) {
            best = cur
        }
        canAdvance = advanceMinPointer()
    }

    return best
}
