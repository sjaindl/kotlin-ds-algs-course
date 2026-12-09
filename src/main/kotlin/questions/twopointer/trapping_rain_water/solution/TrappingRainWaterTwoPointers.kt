package questions.twopointer.trapping_rain_water.solution

import kotlin.math.max

/*
Two pointers start at both ends and move inward, each with the highest bar it has seen so far. Always move the side
with the lower bar: if height[left] < height[right], there is a bar on the right at least as high as everything on
the left, so the water above left is limited only by maxLeft. That side can be finalized, and the pointer moves on.
The same holds for the right side the other way round.

height = [4, 2, 0, 3, 2, 5]
left 0 (4) < right 5 (5): maxLeft = 4, water 0
left 1 (2) < 5: water 4 - 2 = 2
left 2 (0) < 5: water 4 - 0 = 4
left 3 (3) < 5: water 4 - 3 = 1
left 4 (2) < 5: water 4 - 2 = 2 --> 9

n: number of bars
T: O(n)
S: O(1)

left = 0, right = n - 1, maxLeft = 0, maxRight = 0, total = 0
while left < right:
    if height[left] < height[right]:
        maxLeft = max(maxLeft, height[left])
        total += maxLeft - height[left]
        left++
    else:
        maxRight = max(maxRight, height[right])
        total += maxRight - height[right]
        right--
return total
 */

fun trapTwoPointers(height: IntArray): Int {
    if (height.size <= 2) return 0

    var totalFilledArea = 0

    var left = 0
    var right = height.size - 1
    var maxLeft = 0
    var maxRight = 0

    while (left < right) {
        if (height[left] < height[right]) {
            maxLeft = max(maxLeft, height[left])
            totalFilledArea += max(0, maxLeft - height[left])

            left++
        } else {
            maxRight = max(maxRight, height[right])
            totalFilledArea += max(0, maxRight - height[right])

            right--
        }
    }

    return totalFilledArea
}
