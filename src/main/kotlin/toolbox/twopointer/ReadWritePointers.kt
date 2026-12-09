package toolbox.twopointer

/*
Read and write pointers
Both pointers move left to right, with different jobs: read visits every element, write marks where the next kept
element goes. Everything before write is the result so far. write never overtakes read, so nothing is overwritten
before it has been read. Kept elements keep their order (stable). If the order doesn't matter, filling each gap with
the last element needs fewer writes (unstable).

When to reach for it: "in place", "O(1) extra space": remove elements, remove duplicates from a sorted array, move
zeros to the end, pack the characters that stay in front.

Seen in:
    questions/twopointer/shift_word_back/solution/ShiftWordBackReadWrite.kt     pack the kept characters, word to the back
    lectures/two_pointers/03_same_direction.md                                  remove duplicates, move zeros, unstable remove

Kotlin: arrays can't shrink, so these functions return the new length; only the first `length` elements count.
The rest still holds old values: fill it (e.g. with zeros) if the caller looks at it.

[0, 1, 0, 3, 12].keepInPlace { it != 0 } -> 3, array starts with [1, 3, 12]; fill the rest with 0 to move zeros
removeDuplicatesSorted([1, 1, 2, 3, 3]) -> 3, array starts with [1, 2, 3]
removeUnstable([3, 2, 2, 3, 4], 3) -> 3, array starts with [4, 2, 2]

n: number of elements
T: O(n)
S: O(1)
 */

// moves the elements that pass keep to the front in their order, returns how many there are
fun IntArray.keepInPlace(keep: (Int) -> Boolean): Int {
    var write = 0
    for (read in indices) {
        if (keep(this[read])) {
            this[write] = this[read]
            write++
        }
    }
    return write
}

// keeps the first of every run of equal values in a sorted array, returns how many values are left
fun removeDuplicatesSorted(sorted: IntArray): Int {
    if (sorted.isEmpty()) return 0

    var write = 1
    for (read in 1 until sorted.size) {
        if (sorted[read] != sorted[write - 1]) {
            sorted[write] = sorted[read]
            write++
        }
    }
    return write
}

// removes every occurrence of value by moving the last element into each gap, the order changes; returns the new length
fun removeUnstable(numbers: IntArray, value: Int): Int {
    var index = 0
    var end = numbers.size
    while (index < end) {
        if (numbers[index] == value) {
            end--
            numbers[index] = numbers[end]
        } else {
            index++
        }
    }
    return end
}
