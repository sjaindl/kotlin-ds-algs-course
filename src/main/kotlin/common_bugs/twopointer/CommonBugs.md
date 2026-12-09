# Common bugs in two pointer questions

Each entry in this list first shows a common bug, with a wrong snippet and a fixed one. Negative modulo, overwriting
a value before reading it, pointers that never meet and `<` vs `<=` with equal values are in the array list
(`common_bugs/array/CommonBugs.md`, bugs 4, 8, 14 and 15).

## 1. `left <= right` in a pair search

Two converging pointers stand for two *different* elements. With `<=`, the loop runs once more when both pointers are
on the same index, and pairs an element with itself: `[1, 3, 5]` with target 10 finds 5 + 5. A palindrome check gets
away with `<=` (the middle character equals itself), a pair search doesn't.

Seen in: `toolbox/twopointer/ConvergingPointers.kt`

**Wrong**
```kotlin
// [1, 3, 5], target 10 -> (2, 2)
while (left <= right) {
    val sum = sorted[left] + sorted[right]
    when {
        sum == target -> return left to right
        sum < target -> left++
        else -> right--
    }
}
```

**Correct**
```kotlin
// [1, 3, 5], target 10 -> null
while (left < right) {
    val sum = sorted[left] + sorted[right]
    when {
        sum == target -> return left to right
        sum < target -> left++
        else -> right--
    }
}
```

## 2. Not moving after a match

When the loop collects *all* pairs instead of returning the first one, the match branch has to move the pointers too.
Otherwise nothing changes in the next iteration: the same pair is added again and again, and the loop never ends.

Seen in: `toolbox/twopointer/SkipDuplicates.kt`

**Wrong**
```kotlin
// [1, 2, 3, 4], target 5 -> never ends, adds (1, 4) forever
while (left < right) {
    val sum = sorted[left] + sorted[right]
    when {
        sum < target -> left++
        sum > target -> right--
        else -> pairs.add(sorted[left] to sorted[right])
    }
}
```

**Correct**
```kotlin
// [1, 2, 3, 4], target 5 -> [(1, 4), (2, 3)]
while (left < right) {
    val sum = sorted[left] + sorted[right]
    when {
        sum < target -> left++
        sum > target -> right--
        else -> {
            pairs.add(sorted[left] to sorted[right])
            left++
            right--
        }
    }
}
```

## 3. Moving the wrong pointer

Every move must throw away only candidates that can't be the answer. In Trapping Rain Water, the side with the
*lower* bar can be finalized, because the other side is at least as high. Moving the higher side computes water
against a wall that isn't known to be there, and the result is wrong without any error.

Seen in: `questions/twopointer/trapping_rain_water/solution/TrappingRainWaterTwoPointers.kt`

**Wrong**
```kotlin
// [4, 2, 0, 3, 2, 5] -> 7, [2, 0, 3] -> 0
if (height[left] > height[right]) {
    maxLeft = max(maxLeft, height[left])
    total += maxLeft - height[left]
    left++
} else {
    maxRight = max(maxRight, height[right])
    total += maxRight - height[right]
    right--
}
```

**Correct**
```kotlin
// [4, 2, 0, 3, 2, 5] -> 9, [2, 0, 3] -> 2
if (height[left] < height[right]) {
    maxLeft = max(maxLeft, height[left])
    total += maxLeft - height[left]
    left++
} else {
    maxRight = max(maxRight, height[right])
    total += maxRight - height[right]
    right--
}
```

## 4. Skipping duplicates past the end

After a match, the skip loops move past repeated values. If every value is the same, they run off the array. Both
loops need `left < right` as their first check, so they stop at the other pointer.

Seen in: `toolbox/twopointer/SkipDuplicates.kt`

**Wrong**
```kotlin
// [2, 2, 2, 2], target 4 -> ArrayIndexOutOfBoundsException: Index 4
pairs.add(sorted[left] to sorted[right])
left++
right--
while (sorted[left] == sorted[left - 1]) {
    left++
}
while (sorted[right] == sorted[right + 1]) {
    right--
}
```

**Correct**
```kotlin
// [2, 2, 2, 2], target 4 -> [(2, 2)]
pairs.add(sorted[left] to sorted[right])
left++
right--
while (left < right && sorted[left] == sorted[left - 1]) {
    left++
}
while (left < right && sorted[right] == sorted[right + 1]) {
    right--
}
```

## 5. Skipping duplicates before the match

Skip duplicates only *after* a pair was found. Skipping them at the start of every iteration jumps over the copies a
pair may need: with `[2, 2, 3]` and target 4, the left pointer lands on the second 2, and 2 + 2 is never checked.

Seen in: `toolbox/twopointer/SkipDuplicates.kt`

**Wrong**
```kotlin
// [2, 2, 3], target 4 -> []
while (left < right) {
    while (left < right && sorted[left] == sorted[left + 1]) {
        left++
    }
    val sum = sorted[left] + sorted[right]
    // ...
}
```

**Correct**
```kotlin
// [2, 2, 3], target 4 -> [(2, 2)]
while (left < right) {
    val sum = sorted[left] + sorted[right]
    // ... skip duplicates inside the match branch (bug 4)
}
```

## 6. Two pointers on unsorted input

Converging pointers only work because the input is sorted: a sum that is too big can only get smaller by moving
`right`. On unsorted input that reasoning is wrong, and the search silently misses pairs that exist.

Seen in: `toolbox/twopointer/ConvergingPointers.kt`

**Wrong**
```kotlin
val numbers = intArrayOf(4, 1, 2, 3)
println(pairWithSum(numbers, 3)) // null, but 1 + 2 = 3
```

**Correct**
```kotlin
val numbers = intArrayOf(4, 1, 2, 3)
println(pairWithSum(numbers.sortedArray(), 3)) // (0, 1), the values 1 and 2
```

## 7. Sorting loses the original indices

If the task asks for indices (Two Sum), the indices from the sorted copy are wrong: they point into an array the
caller never sees. Sort the *indices* by their value and move the pointers over them, or use a hash map instead.

Seen in: `toolbox/twopointer/ConvergingPointers.kt`

**Wrong**
```kotlin
// [4, 1, 2, 3], target 3 -> (0, 1), but numbers[0] + numbers[1] = 5
val sorted = numbers.sortedArray()
return pairWithSum(sorted, target)
```

**Correct**
```kotlin
// [4, 1, 2, 3], target 3 -> (1, 2)
val order = numbers.indices.sortedBy { numbers[it] }
var left = 0
var right = order.size - 1
while (left < right) {
    val sum = numbers[order[left]] + numbers[order[right]]
    when {
        sum == target -> return order[left] to order[right]
        sum < target -> left++
        else -> right--
    }
}
return null
```

## 8. `sort()` changes the caller's array

`IntArray.sort()` sorts in place, so a function that only *checks* something reorders its argument as a side effect.
`sorted()` / `sortedArray()` return a sorted copy and leave the input as it is.

Seen in: `toolbox/twopointer/SkipDuplicates.kt`

**Wrong**
```kotlin
fun hasPair(numbers: IntArray, target: Int): Boolean {
    numbers.sort()
    return pairWithSum(numbers, target) != null
}

val numbers = intArrayOf(4, 1, 2, 3)
hasPair(numbers, 3)
println(numbers.contentToString()) // [1, 2, 3, 4]
```

**Correct**
```kotlin
fun hasPair(numbers: IntArray, target: Int): Boolean {
    val sorted = numbers.sortedArray()
    return pairWithSum(sorted, target) != null
}

val numbers = intArrayOf(4, 1, 2, 3)
hasPair(numbers, 3)
println(numbers.contentToString()) // [4, 1, 2, 3]
```

## 9. Reading past the new length

An array can't shrink, so in-place removal returns the new length. Everything behind it is leftover data: old
values, not the result.

Seen in: `toolbox/twopointer/ReadWritePointers.kt`

**Wrong**
```kotlin
val numbers = intArrayOf(1, 1, 2, 3, 3)
removeDuplicatesSorted(numbers)
println(numbers.contentToString()) // [1, 2, 3, 3, 3]
```

**Correct**
```kotlin
val numbers = intArrayOf(1, 1, 2, 3, 3)
val length = removeDuplicatesSorted(numbers)
println(numbers.take(length)) // [1, 2, 3]
```

## 10. Moving on after a swap-in

The unstable removal fills a gap with the last element. That element hasn't been checked yet, and it can be the value
to remove as well. So `index` must stay where it is after a fill, and only move on when the element is kept.

Seen in: `toolbox/twopointer/ReadWritePointers.kt`

**Wrong**
```kotlin
// [3, 2, 3, 3], value 3 -> 2, [3, 2]
while (index < end) {
    if (numbers[index] == value) {
        end--
        numbers[index] = numbers[end]
    }
    index++
}
```

**Correct**
```kotlin
// [3, 2, 3, 3], value 3 -> 1, [2]
while (index < end) {
    if (numbers[index] == value) {
        end--
        numbers[index] = numbers[end]
    } else {
        index++
    }
}
```

## 11. Merging into an array stops too early

When merging `nums2` into the free space at the end of `nums1`, the loop has to run until `nums2` is empty. If
`nums1` runs out first, the rest of `nums2` still needs to be copied; stopping when either array is empty leaves old
values in the front.

Seen in: `toolbox/twopointer/FillFromBack.kt`

**Wrong**
```kotlin
// [4, 5, 6, _, _, _] + [1, 2, 3] -> [4, 5, 6, 4, 5, 6]
while (i >= 0 && j >= 0) {
    if (nums1[i] > nums2[j]) {
        nums1[write] = nums1[i]
        i--
    } else {
        nums1[write] = nums2[j]
        j--
    }
    write--
}
```

**Correct**
```kotlin
// [4, 5, 6, _, _, _] + [1, 2, 3] -> [1, 2, 3, 4, 5, 6]
while (j >= 0) {
    if (i >= 0 && nums1[i] > nums2[j]) {
        nums1[write] = nums1[i]
        i--
    } else {
        nums1[write] = nums2[j]
        j--
    }
    write--
}
```

## 12. Forgetting the leftover tail

The main loop of a merge stops as soon as one sequence is empty. The other one usually still has elements, and they
belong to the result too.

Seen in: `toolbox/twopointer/TwoSequences.kt`

**Wrong**
```kotlin
// [1, 4, 7] + [2, 3] -> [1, 2, 3]
while (i < a.size && j < b.size) {
    out.add(if (a[i] <= b[j]) a[i++] else b[j++])
}
return out
```

**Correct**
```kotlin
// [1, 4, 7] + [2, 3] -> [1, 2, 3, 4, 7]
while (i < a.size && j < b.size) {
    out.add(if (a[i] <= b[j]) a[i++] else b[j++])
}
while (i < a.size) {
    out.add(a[i++])
}
while (j < b.size) {
    out.add(b[j++])
}
return out
```

## 13. Fast and slow start on the same spot

If slow and fast both start at `start`, the condition `slow != fast` is false right away, the loop never runs, and
the start is returned as the meeting point, although it may not be on the cycle at all. Take the first steps before
the loop.

Seen in: `toolbox/twopointer/FastSlowPointers.kt`

**Wrong**
```kotlin
// next = [2, 3, 1, 4, 2], start 0 -> 0, not on the cycle 2, 1, 3, 4
var slow = start
var fast = start
while (slow != fast) {
    slow = next(slow)
    fast = next(next(fast))
}
return slow
```

**Correct**
```kotlin
// next = [2, 3, 1, 4, 2], start 0 -> 4
var slow = next(start)
var fast = next(next(start))
while (slow != fast) {
    slow = next(slow)
    fast = next(next(fast))
}
return slow
```

## 14. Counting a self-loop as a cycle

Fast and slow also meet on a cycle of length 1, an index that jumps back to itself. Many tasks don't count that as a
cycle (Circular Array Loop asks for length > 1), so check it explicitly after the pointers meet.

Seen in: `questions/twopointer/circular_array_loop/solution/CircularArrayLoopFastSlow.kt`

**Wrong**
```kotlin
// [-1, 2]: 0 -> 1 -> 1 -> ..., meeting at 1 -> true
fun isValid(nums: IntArray, onCycle: Int): Boolean {
    val forward = nums[onCycle] > 0
    var current = next(nums, onCycle)
    while (current != onCycle) {
        if (nums[current] > 0 != forward) {
            return false
        }
        current = next(nums, current)
    }
    return true
}
```

**Correct**
```kotlin
// [-1, 2]: 0 -> 1 -> 1 -> ..., meeting at 1 -> false
fun isValid(nums: IntArray, onCycle: Int): Boolean {
    if (next(nums, onCycle) == onCycle) {
        return false
    }
    val forward = nums[onCycle] > 0
    var current = next(nums, onCycle)
    while (current != onCycle) {
        if (nums[current] > 0 != forward) {
            return false
        }
        current = next(nums, current)
    }
    return true
}
```
