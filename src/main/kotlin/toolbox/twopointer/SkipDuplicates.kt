package toolbox.twopointer

/*
Skip duplicates
On sorted input, equal values sit next to each other. To report every pair only once, a match doesn't end the loop:
store it, move both pointers, then skip past repeated values on both sides. Each skip loop also checks left < right,
so it can't run past the other pointer or out of the array.

When to reach for it: "all pairs / triplets without duplicates", after sorting. For triplets, also skip repeated
values of the fixed first element.

Seen in:
    lectures/two_pointers/02_converging_pointers.md     slide 5, all pairs that sum to 6

Kotlin: sort a copy (sorted(), or copyOf().apply { sort() }) if the caller's array must stay as it is.

uniquePairsWithSum([5, 1, 3, 4, 1, 5, 2, 3], 6): sorted [1, 1, 2, 3, 3, 4, 5, 5] -> [(1, 5), (2, 4), (3, 3)]
without the skip loops, (1, 5) would show up twice

n: number of elements
T: O(n log n) for sorting, O(n) for the pointers
S: O(n) for the sorted copy
 */

// every pair of values (smaller first) that adds up to target, each pair once
fun uniquePairsWithSum(numbers: IntArray, target: Int): List<Pair<Int, Int>> {
    val sorted = numbers.sorted()
    val pairs = mutableListOf<Pair<Int, Int>>()
    var left = 0
    var right = sorted.size - 1

    while (left < right) {
        val sum = sorted[left] + sorted[right]
        when {
            sum < target -> left++
            sum > target -> right--
            else -> {
                pairs.add(sorted[left] to sorted[right])
                left++
                right--
                while (left < right && sorted[left] == sorted[left - 1]) {
                    left++
                }
                while (left < right && sorted[right] == sorted[right + 1]) {
                    right--
                }
            }
        }
    }
    return pairs
}
