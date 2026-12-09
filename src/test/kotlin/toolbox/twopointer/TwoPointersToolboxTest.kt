package toolbox.twopointer

import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class TwoPointersToolboxTest {

    @Test
    fun `pair with sum`() {
        assertEquals(2 to 3, pairWithSum(intArrayOf(1, 3, 4, 6, 8, 11), 10))
        assertEquals(0 to 1, pairWithSum(intArrayOf(2, 7, 11, 15), 9)) // first two values
        assertEquals(1 to 2, pairWithSum(intArrayOf(-3, -1, 4, 9), 3)) // negative values
        assertNull(pairWithSum(intArrayOf(1, 3, 4, 6, 8, 11), 13)) // no pair
        assertNull(pairWithSum(intArrayOf(5), 10)) // single element can't pair with itself
        assertNull(pairWithSum(intArrayOf(), 0)) // empty
        assertEquals(0 to 1, pairWithSum(intArrayOf(3, 3), 6)) // equal values at different indices
    }

    @Test
    fun `is palindrome`() {
        assertTrue(isPalindrome("racecar")) // odd length
        assertTrue(isPalindrome("abba")) // even length
        assertFalse(isPalindrome("kotlin"))
        assertFalse(isPalindrome("ab"))
        assertTrue(isPalindrome("a")) // single character
        assertTrue(isPalindrome("")) // empty
    }

    @Test
    fun `unique pairs with sum`() {
        assertEquals(listOf(1 to 5, 2 to 4, 3 to 3), uniquePairsWithSum(intArrayOf(5, 1, 3, 4, 1, 5, 2, 3), 6))
        assertEquals(listOf(2 to 2), uniquePairsWithSum(intArrayOf(2, 2, 2, 2), 4)) // all duplicates: one pair
        assertEquals(emptyList(), uniquePairsWithSum(intArrayOf(3), 6)) // a single 3 can't pair with itself
        assertEquals(emptyList(), uniquePairsWithSum(intArrayOf(1, 2), 10)) // no pair
        assertEquals(emptyList(), uniquePairsWithSum(intArrayOf(), 0)) // empty
        val input = intArrayOf(4, 1, 3)
        uniquePairsWithSum(input, 4)
        assertContentEquals(intArrayOf(4, 1, 3), input) // the input stays unsorted
    }

    @Test
    fun `keep in place`() {
        val numbers = intArrayOf(0, 1, 0, 3, 12)
        assertEquals(3, numbers.keepInPlace { it != 0 })
        assertContentEquals(intArrayOf(1, 3, 12), numbers.copyOf(3)) // stable: the order is kept
        assertEquals(0, intArrayOf(0, 0).keepInPlace { it != 0 }) // nothing kept
        assertEquals(2, intArrayOf(1, 2).keepInPlace { true }) // everything kept
        assertEquals(0, intArrayOf().keepInPlace { true }) // empty
    }

    @Test
    fun `remove duplicates sorted`() {
        val numbers = intArrayOf(1, 1, 2, 3, 3)
        assertEquals(3, removeDuplicatesSorted(numbers))
        assertContentEquals(intArrayOf(1, 2, 3), numbers.copyOf(3))
        assertEquals(1, removeDuplicatesSorted(intArrayOf(7, 7, 7))) // all equal
        assertEquals(3, removeDuplicatesSorted(intArrayOf(1, 2, 3))) // no duplicates
        assertEquals(1, removeDuplicatesSorted(intArrayOf(5))) // single element
        assertEquals(0, removeDuplicatesSorted(intArrayOf())) // empty
    }

    @Test
    fun `remove unstable`() {
        val numbers = intArrayOf(3, 2, 2, 3, 4)
        assertEquals(3, removeUnstable(numbers, 3))
        assertContentEquals(intArrayOf(4, 2, 2), numbers.copyOf(3)) // the order changed
        assertEquals(0, removeUnstable(intArrayOf(3, 3, 3), 3)) // everything removed
        assertEquals(2, removeUnstable(intArrayOf(1, 2), 3)) // nothing to remove
        val last = intArrayOf(1, 3)
        assertEquals(1, removeUnstable(last, 3)) // the value is the last element
        assertEquals(1, last[0])
        assertEquals(0, removeUnstable(intArrayOf(), 3)) // empty
    }

    @Test
    fun `merge into`() {
        val nums1 = intArrayOf(1, 3, 5, 0, 0)
        mergeInto(nums1, 3, intArrayOf(2, 4))
        assertContentEquals(intArrayOf(1, 2, 3, 4, 5), nums1)
        val empty1 = intArrayOf(0, 0)
        mergeInto(empty1, 0, intArrayOf(1, 2)) // nums1 has no values yet
        assertContentEquals(intArrayOf(1, 2), empty1)
        val nothingToMerge = intArrayOf(1, 2)
        mergeInto(nothingToMerge, 2, intArrayOf()) // nums2 is empty
        assertContentEquals(intArrayOf(1, 2), nothingToMerge)
        val allSmaller = intArrayOf(4, 5, 6, 0, 0, 0)
        mergeInto(allSmaller, 3, intArrayOf(1, 2, 3)) // nums2 goes entirely in front
        assertContentEquals(intArrayOf(1, 2, 3, 4, 5, 6), allSmaller)
        val ties = intArrayOf(2, 2, 0, 0)
        mergeInto(ties, 2, intArrayOf(2, 2)) // equal values
        assertContentEquals(intArrayOf(2, 2, 2, 2), ties)
    }

    @Test
    fun `meeting index and cycle length`() {
        val next = intArrayOf(2, 3, 1, 4, 2)
        val meeting = meetingIndex(0) { next[it] }
        assertEquals(4, meeting)
        assertEquals(4, cycleLength(meeting) { next[it] })
        assertEquals(0, meetingIndex(0) { 0 }) // self-loop
        assertEquals(1, cycleLength(0) { 0 })
        val circular = intArrayOf(2, -1, 1, 2, 2) // circular array loop example 1, jumps with .mod
        val jump = { i: Int -> (i + circular[i]).mod(circular.size) }
        val onCycle = meetingIndex(1, jump) // 1 -> 0, then the cycle 0 -> 2 -> 3 -> 0
        assertTrue(onCycle in setOf(0, 2, 3))
        assertEquals(3, cycleLength(onCycle, jump))
    }

    @Test
    fun `merge sorted`() {
        assertEquals(listOf(1, 2, 3, 4, 7, 8, 9), mergeSorted(intArrayOf(1, 4, 7), intArrayOf(2, 3, 8, 9)))
        assertEquals(listOf(1, 2), mergeSorted(intArrayOf(), intArrayOf(1, 2))) // first one empty
        assertEquals(listOf(1, 2), mergeSorted(intArrayOf(1, 2), intArrayOf())) // second one empty
        assertEquals(emptyList(), mergeSorted(intArrayOf(), intArrayOf())) // both empty
        assertEquals(listOf(1, 1, 2, 2), mergeSorted(intArrayOf(1, 2), intArrayOf(1, 2))) // ties
    }

    @Test
    fun `intersect sorted`() {
        assertEquals(listOf(2, 2, 5), intersectSorted(intArrayOf(1, 2, 2, 3, 5), intArrayOf(2, 2, 4, 5)))
        assertEquals(listOf(2), intersectSorted(intArrayOf(2, 2), intArrayOf(2))) // as often as in both
        assertEquals(emptyList(), intersectSorted(intArrayOf(1, 3), intArrayOf(2, 4))) // nothing in common
        assertEquals(emptyList(), intersectSorted(intArrayOf(), intArrayOf(1))) // one empty
    }

    @Test
    fun `is subsequence`() {
        assertTrue(isSubsequence("ace", "abcde"))
        assertFalse(isSubsequence("aec", "abcde")) // wrong order
        assertTrue(isSubsequence("", "abc")) // empty s
        assertFalse(isSubsequence("a", "")) // empty t
        assertTrue(isSubsequence("abc", "abc")) // equal strings
        assertFalse(isSubsequence("aa", "a")) // s longer than t
    }
}
