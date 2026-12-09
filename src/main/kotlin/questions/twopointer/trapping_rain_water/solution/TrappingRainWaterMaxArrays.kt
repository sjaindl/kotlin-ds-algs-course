package questions.twopointer.trapping_rain_water.solution

import kotlin.math.max
import kotlin.math.min

/*
The brute force scans the same bars over and over. Instead, compute the highest bar on the left of every index in one
pass from the left, and the highest bar on the right in one pass from the right. Then every bar needs only a lookup.

height   = [4, 2, 0, 3, 2, 5]
leftMax  = [0, 4, 4, 4, 4, 4]
rightMax = [5, 5, 5, 5, 5, 0]
water    = [0, 2, 4, 1, 2, 0] --> 9

n: number of bars
T: O(n)
S: O(n) (two arrays of size n)

leftMax[i] = max(leftMax[i - 1], height[i - 1]), leftMax[0] = 0
rightMax[i] = max(rightMax[i + 1], height[i + 1]), rightMax[n - 1] = 0
total = sum over 1 until n - 1 of max(0, min(leftMax[i], rightMax[i]) - height[i])
 */

fun trapMaxArrays(height: IntArray): Int {
    if (height.size <= 2) return 0

    var totalFilledArea = 0

    val leftMax = IntArray(height.size)
    val rightMax = IntArray(height.size)

    for (index in height.indices) {
        leftMax[index] = if (index == 0) 0 else max(leftMax[index - 1], height[index - 1])
    }

    for (index in height.size - 1 downTo 0) {
        rightMax[index] = if (index == height.size - 1) 0 else max(rightMax[index + 1], height[index + 1])
    }

    for (index in 1 until height.size - 1) {
        totalFilledArea += max(0, min(leftMax[index], rightMax[index]) - height[index])
    }

    return totalFilledArea
}
