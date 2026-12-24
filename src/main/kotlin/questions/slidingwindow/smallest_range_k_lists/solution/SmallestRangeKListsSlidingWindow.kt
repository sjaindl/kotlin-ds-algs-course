package questions.slidingwindow.smallest_range_k_lists.solution

/*
Merge all values into one list sorted by value, and remember the list each value comes from. A range covers every
list exactly when its window over the merged values contains all k list indices, so this is a minimum window: grow
right until all lists are in the window, then record the range and shrink from the left.

nums = [[4, 10, 15, 24, 26], [0, 9, 12, 20], [5, 18, 22, 30]]
merged = 0(1) 4(0) 5(2) 9(1) 10(0) 12(1) 15(0) 18(2) 20(1) 22(2) 24(0) 26(0) 30(2)
window 0, 4, 5   -> all lists -> [0, 5], drop 0
window 4, 5, 9   -> all lists -> [4, 9] isn't narrower, drop 4
...
window 20, 22, 24 -> all lists -> [20, 24], width 4 --> [20, 24]

n: total number of values in all lists
k: number of lists
T: O(n log n)
S: O(n + k)

merged = every (value, list) pair, sorted by value
frequency = empty map from list to its number of values in the window
left = 0, right = 0
loop:
    if frequency has fewer than k lists:
        if right == n: stop
        frequency[list of merged[right]]++, right++
    else:
        if [merged[left], merged[right - 1]] is better than best: best = it
        frequency[list of merged[left]]--, remove the list at 0, left++
return best
 */

private data class Element(val value: Int, val listIndex: Int)

fun smallestRangeSlidingWindow(nums: List<List<Int>>): IntArray {
    if (nums.isEmpty()) return intArrayOf()

    val merged = nums.flatMapIndexed { index, list ->
        list.map { value ->
            Element(value = value, listIndex = index)
        }
    }.sortedBy { element ->
        element.value
    }

    val frequency = mutableMapOf<Int, Int>()
    var left = 0
    var right = 0

    var bestLeft = 0
    var bestRight = 0
    var hasBest = false

    fun shouldReplace(curLeft: Int, curRight: Int): Boolean {
        if (!hasBest) return true
        val curWidth = curRight - curLeft
        val bestWidth = bestRight - bestLeft
        return curWidth < bestWidth || (curWidth == bestWidth && curLeft < bestLeft)
    }

    while (true) {
        val mustGrow = frequency.size < nums.size

        if (mustGrow) {
            if (right == merged.size) break
            val id = merged[right].listIndex
            frequency[id] = (frequency[id] ?: 0) + 1
            right++
        } else {
            val curLeft = merged[left].value
            val curRight = merged[right - 1].value
            if (shouldReplace(curLeft, curRight)) {
                bestLeft = curLeft
                bestRight = curRight
                hasBest = true
            }

            val id = merged[left].listIndex
            val count = frequency[id] ?: 0
            if (count < 2) {
                frequency.remove(id)
            } else {
                frequency[id] = count - 1
            }
            left++
        }
    }

    return intArrayOf(bestLeft, bestRight)
}
