package toolbox.twopointer.runners

import toolbox.twopointer.cycleLength
import toolbox.twopointer.intersectSorted
import toolbox.twopointer.isPalindrome
import toolbox.twopointer.isSubsequence
import toolbox.twopointer.keepInPlace
import toolbox.twopointer.meetingIndex
import toolbox.twopointer.mergeInto
import toolbox.twopointer.mergeSorted
import toolbox.twopointer.pairWithSum
import toolbox.twopointer.removeDuplicatesSorted
import toolbox.twopointer.removeUnstable
import toolbox.twopointer.uniquePairsWithSum

fun main() {
    println("Converging pointers")
    println("  pairWithSum([1, 3, 4, 6, 8, 11], 10) = ${pairWithSum(intArrayOf(1, 3, 4, 6, 8, 11), 10)}")
    println("  pairWithSum([1, 3, 4, 6, 8, 11], 13) = ${pairWithSum(intArrayOf(1, 3, 4, 6, 8, 11), 13)}")
    println("  isPalindrome(\"racecar\") = ${isPalindrome("racecar")}, isPalindrome(\"kotlin\") = ${isPalindrome("kotlin")}")
    println()

    println("Skip duplicates")
    println("  uniquePairsWithSum([5, 1, 3, 4, 1, 5, 2, 3], 6) = ${uniquePairsWithSum(intArrayOf(5, 1, 3, 4, 1, 5, 2, 3), 6)}")
    println()

    println("Read and write pointers")
    val zeros = intArrayOf(0, 1, 0, 3, 12)
    val kept = zeros.keepInPlace { it != 0 }
    zeros.fill(0, kept)
    println("  move zeros: [0, 1, 0, 3, 12] -> ${zeros.contentToString()} ($kept kept)")
    val sorted = intArrayOf(1, 1, 2, 3, 3)
    val distinct = removeDuplicatesSorted(sorted)
    println("  removeDuplicatesSorted([1, 1, 2, 3, 3]) = $distinct -> ${sorted.take(distinct)}")
    val values = intArrayOf(3, 2, 2, 3, 4)
    val length = removeUnstable(values, 3)
    println("  removeUnstable([3, 2, 2, 3, 4], 3) = $length -> ${values.take(length)} (order changed)")
    println()

    println("Fill from the back")
    val nums1 = intArrayOf(1, 3, 5, 0, 0)
    mergeInto(nums1, 3, intArrayOf(2, 4))
    println("  mergeInto([1, 3, 5, _, _], m = 3, [2, 4]) -> ${nums1.contentToString()}")
    println()

    println("Fast and slow pointers")
    val next = intArrayOf(2, 3, 1, 4, 2)
    val meeting = meetingIndex(0) { next[it] }
    println("  next = ${next.contentToString()}: meetingIndex(0) = $meeting, cycleLength = ${cycleLength(meeting) { next[it] }}")
    println()

    println("One pointer per sequence")
    println("  mergeSorted([1, 4, 7], [2, 3, 8, 9]) = ${mergeSorted(intArrayOf(1, 4, 7), intArrayOf(2, 3, 8, 9))}")
    println("  intersectSorted([1, 2, 2, 3, 5], [2, 2, 4, 5]) = ${intersectSorted(intArrayOf(1, 2, 2, 3, 5), intArrayOf(2, 2, 4, 5))}")
    println("  isSubsequence(\"ace\", \"abcde\") = ${isSubsequence("ace", "abcde")}, isSubsequence(\"aec\", \"abcde\") = ${isSubsequence("aec", "abcde")}")
}
