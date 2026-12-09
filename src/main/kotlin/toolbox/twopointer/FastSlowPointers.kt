package toolbox.twopointer

/*
Fast and slow pointers (Floyd's tortoise and hare)
When every position has exactly one next position, every walk ends in a cycle. A slow pointer moves one step, a fast
pointer two steps at a time. Once both are on the cycle, the distance between them shrinks by one per step, so fast
can't jump over slow: they meet on the cycle within one round. O(1) space instead of a visited set.

When to reach for it: "detect a cycle" on an index array (i -> next(i)), a function graph, or a linked list; "find
the duplicate" with values in 1..n; whenever a visited set would cost O(n) space.

Seen in:
    questions/twopointer/circular_array_loop/solution/CircularArrayLoopFastSlow.kt     find the cycle, then check it
    lectures/two_pointers/03_same_direction.md                                       duplicate in n + 1 values

Kotlin: circular indices need .mod(n), because % keeps the sign: (-1) % 5 is -1. Floyd's second phase, which finds
where the cycle starts, comes with the linked lists.

next = [2, 3, 1, 4, 2] (i -> next[i]): from 0, slow 2, 1, 3, 4 and fast 1, 4, 1, 4 meet at 4; the cycle is
2 -> 1 -> 3 -> 4 -> 2, cycleLength = 4

n: number of positions
T: O(n) (at most the tail plus one round of the cycle)
S: O(1)
 */

// a position on the cycle that the walk from start ends in, found where slow and fast meet
fun meetingIndex(start: Int, next: (Int) -> Int): Int {
    var slow = next(start)
    var fast = next(next(start))

    while (slow != fast) {
        slow = next(slow)
        fast = next(next(fast))
    }
    return slow
}

// the number of positions on the cycle through onCycle, 1 for a self-loop
fun cycleLength(onCycle: Int, next: (Int) -> Int): Int {
    var length = 1
    var current = next(onCycle)

    while (current != onCycle) {
        length++
        current = next(current)
    }
    return length
}
