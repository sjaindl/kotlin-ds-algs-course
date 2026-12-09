package questions.twopointer.trapping_rain_water.solution

import kotlin.math.max
import kotlin.math.min

/*
The water above a bar is limited by the highest bar on its left and the highest bar on its right: it rises to the
lower of the two. For every bar, scan both sides for their maximum.

height = [4, 2, 0, 3, 2, 5]
index 2: leftMax = 4, rightMax = 5 -> min(4, 5) - 0 = 4 units

n: number of bars
T: O(n²) (a scan of both sides for every bar)
S: O(1)

total = 0
for index in 1 until n - 1:
    leftMax = max of height[0 until index]
    rightMax = max of height[index + 1 until n]
    total += max(0, min(leftMax, rightMax) - height[index])
return total
 */

fun trapBruteforce(height: IntArray): Int {
    if (height.size <= 2) return 0

    var totalFilledArea = 0

    for (index in 1 until height.size - 1) {
        var leftMax = 0
        for (left in 0 until index) {
            leftMax = max(leftMax, height[left])
        }

        var rightMax = 0
        for (right in index + 1 until height.size) {
            rightMax = max(rightMax, height[right])
        }

        totalFilledArea += max(0, min(leftMax, rightMax) - height[index])
    }

    return totalFilledArea
}
