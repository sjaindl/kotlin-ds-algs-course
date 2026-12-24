# Common bugs in sliding window questions

Each entry in this list first shows a common bug, with a wrong snippet and a fixed one. Integer overflow, the start
value of a running min / max and aliasing instead of copying are in the array list (`common_bugs/array/CommonBugs.md`,
bugs 6, 7 and 11); overflow when counting pairs is in the hashmap list (`common_bugs/hashmap/CommonBugs.md`, bug 13).
The sliding window variants of those bugs are repeated here because they show up so often in this section.

## 1. Growing a minimum window past the end

A minimum window loops `while (true)` and grows while the window is not valid yet. When the rest of the array can't
make it valid, there is nothing left to grow: without the `right == nums.size` check, `nums[right]` reads past the
end. `[1, 2, 1]` with k = 3 crashes with an `ArrayIndexOutOfBoundsException` instead of returning -1.

Seen in: `toolbox/slidingwindow/MinimumWindow.kt`,
`questions/slidingwindow/shortest_all_letters/solution/ShortestAllLettersSlidingWindow.kt`,
`questions/slidingwindow/smallest_range_k_lists/solution/SmallestRangeKListsSlidingWindow.kt`

**Wrong**
```kotlin
// [1, 2, 1], k = 3 -> ArrayIndexOutOfBoundsException
while (true) {
    val mustGrow = k > frequencies.size
    if (mustGrow) {
        val count = frequencies[nums[right]] ?: 0
        frequencies[nums[right]] = count + 1
        right++
    } else {
        // ... record, then shrink ...
    }
}
```

**Correct**
```kotlin
// [1, 2, 1], k = 3 -> -1
while (true) {
    val mustGrow = k > frequencies.size
    if (mustGrow) {
        if (right == nums.size) break // cannot grow anymore
        val count = frequencies[nums[right]] ?: 0
        frequencies[nums[right]] = count + 1
        right++
    } else {
        // ... record, then shrink ...
    }
}
```

## 2. Recording a maximum window before growing

A maximum window is valid right *after* it has grown. Recording before `right++` measures the window one element
too early, so the last and longest window is never recorded: `[1, 2, 1, 2, 3]` with k = 2 reports 3 instead of 4.

Seen in: `toolbox/slidingwindow/MaximumWindow.kt`

**Wrong**
```kotlin
// [1, 2, 1, 2, 3], k = 2 -> 3
if (canGrow) {
    longest = maxOf(longest, right - left)
    val count = frequencies[nums[right]] ?: 0
    frequencies[nums[right]] = count + 1
    right++
}
```

**Correct**
```kotlin
// [1, 2, 1, 2, 3], k = 2 -> 4
if (canGrow) {
    val count = frequencies[nums[right]] ?: 0
    frequencies[nums[right]] = count + 1
    right++
    longest = maxOf(longest, right - left)
}
```

## 3. Recording a minimum window after shrinking

A minimum window is the opposite: it's valid *before* it shrinks. Recording after `left++` measures a window that's
one element shorter, and may not be valid any more: `[1, 2, 1, 3, 4]` with k = 3 reports 2 instead of 3.

Seen in: `toolbox/slidingwindow/MinimumWindow.kt`,
`questions/slidingwindow/shortest_all_letters/solution/ShortestAllLettersSlidingWindow.kt`

**Wrong**
```kotlin
// [1, 2, 1, 3, 4], k = 3 -> 2
} else {
    val count = frequencies[nums[left]] ?: 0
    if (count < 2) frequencies.remove(nums[left])
    else frequencies[nums[left]] = count - 1
    left++
    shortest = minOf(shortest, right - left)
}
```

**Correct**
```kotlin
// [1, 2, 1, 3, 4], k = 3 -> 3
} else {
    shortest = minOf(shortest, right - left)
    val count = frequencies[nums[left]] ?: 0
    if (count < 2) frequencies.remove(nums[left])
    else frequencies[nums[left]] = count - 1
    left++
}
```

## 4. Keeping keys with count 0 in the frequency map

When `frequencies.size` stands for "distinct values in the window", a value that left the window has to be removed,
not just set to 0. Otherwise the size never goes down, and new values never fit: `[1, 2, 3, 3, 3]` with k = 2 keeps
the key 1, so the 3s can't join `[2]`, and it reports 2 instead of 4.

Seen in: `toolbox/slidingwindow/MaximumWindow.kt`,
`questions/slidingwindow/smallest_range_k_lists/solution/SmallestRangeKListsSlidingWindow.kt`

**Wrong**
```kotlin
// [1, 2, 3, 3, 3], k = 2 -> 2
} else {
    val count = frequencies[nums[left]] ?: 0
    frequencies[nums[left]] = count - 1
    left++
}
```

**Correct**
```kotlin
// [1, 2, 3, 3, 3], k = 2 -> 4
} else {
    val count = frequencies[nums[left]] ?: 0
    if (count < 2) frequencies.remove(nums[left])
    else frequencies[nums[left]] = count - 1
    left++
}
```

## 5. Recording a fixed window before it's full

A fixed window only exists once it holds k elements. Recording on every step compares partial sums with full ones.
With positive numbers this usually goes unnoticed, with negative numbers it doesn't: `[-1, -2, -3]` with k = 2
reports -1, which is the sum of a single element.

Seen in: `toolbox/slidingwindow/FixedWindow.kt`

**Wrong**
```kotlin
// [-1, -2, -3], k = 2 -> -1
currentSum += nums[right]
right++
maxSum = maxOf(maxSum, currentSum)
if (right - left == k) {
    currentSum -= nums[left]
    left++
}
```

**Correct**
```kotlin
// [-1, -2, -3], k = 2 -> -3
currentSum += nums[right]
right++
if (right - left == k) {
    maxSum = maxOf(maxSum, currentSum)
    currentSum -= nums[left]
    left++
}
```

## 6. `right - left + 1` after `right++`

In our windows, `right` is the first index *outside* the window once it has moved on: the window is
`[left, right)`, and its length is `right - left`. Adding 1, as for an inclusive `[left, right]`, is off by one:
`[1, 2, 1, 2, 3]` with k = 2 reports 5 instead of 4.

Seen in: `toolbox/slidingwindow/MaximumWindow.kt`, `toolbox/slidingwindow/MinimumWindow.kt`

**Wrong**
```kotlin
// [1, 2, 1, 2, 3], k = 2 -> 5
right++
longest = maxOf(longest, right - left + 1)
```

**Correct**
```kotlin
// [1, 2, 1, 2, 3], k = 2 -> 4
right++
longest = maxOf(longest, right - left)
```

## 7. Forgetting the last run in a resetting window

If the answer is only recorded when a run *breaks*, the run that is still going when the loop ends is never recorded:
`[1, 1, 0, 1, 1, 1]` reports 2 instead of 3. Record every time the window grows.

Seen in: `toolbox/slidingwindow/ResettingWindow.kt`

**Wrong**
```kotlin
// [1, 1, 0, 1, 1, 1] -> 2
if (canGrow) {
    right++
} else {
    longest = maxOf(longest, right - left)
    left = right + 1
    right++
}
```

**Correct**
```kotlin
// [1, 1, 0, 1, 1, 1] -> 3
if (canGrow) {
    right++
    longest = maxOf(longest, right - left)
} else {
    left = right + 1
    right++
}
```

## 8. Kadane's algorithm starting at 0

Kadane's algorithm is a resetting window. Starting `maxSum` at 0 assumes an empty subarray is allowed. If at least
one element has to be taken, an all-negative array returns 0 instead of its largest element: `[-3, -1, -2]` reports 0
instead of -1.

Seen in: `toolbox/slidingwindow/ResettingWindow.kt`

**Wrong**
```kotlin
// [-3, -1, -2] -> 0
var runningSum = 0L
var maxSum = 0L
```

**Correct**
```kotlin
// [-3, -1, -2] -> -1
var runningSum = 0L
var maxSum = nums.max().toLong()
```

## 9. `Int` overflow when counting windows

Counting windows adds `right - left` for every grow step, so the total can be as large as n * (n + 1) / 2. For
n = 100,000 that's about 5 * 10^9, far above `Int.MAX_VALUE`. The count silently wraps around: 100,000 equal values
with k = 1 report 705082704 instead of 5000050000. Window sums of large values have the same problem.

Seen in: `toolbox/slidingwindow/CountingWindows.kt`

**Wrong**
```kotlin
// 100,000 ones, k = 1 -> 705082704
var totalCount = 0
// ...
right++
totalCount += right - left
```

**Correct**
```kotlin
// 100,000 ones, k = 1 -> 5000050000
var totalCount = 0L
// ...
right++
totalCount += right - left
```

## 10. Sliding over negative numbers

Shrinking a sum window only works if adding an element never makes the sum smaller, which holds for non-negative
numbers. With negative numbers, dropping an element from the left can *increase* the sum, so the window gives up on
starts too early: `[3, -2, 4]` with target 4 reports 3, but `[4]` alone has length 1. Use prefix sums (plus a
monotonic deque for O(n)) instead.

Seen in: `toolbox/slidingwindow/MinimumWindow.kt`

**Wrong**
```kotlin
// [3, -2, 4], target 4 -> 3
while (true) {
    val mustGrow = sum < target
    if (mustGrow) {
        if (right == nums.size) break
        sum += nums[right]
        right++
    } else {
        shortest = minOf(shortest, right - left)
        sum -= nums[left]
        left++
    }
}
```

**Correct**
```kotlin
// [3, -2, 4], target 4 -> 1
val prefix = LongArray(nums.size + 1)
for (i in nums.indices) prefix[i + 1] = prefix[i] + nums[i]
for (left in nums.indices) {
    for (right in left + 1..nums.size) {
        if (prefix[right] - prefix[left] >= target) shortest = minOf(shortest, right - left)
    }
}
```

## 11. Counting "exactly k" windows directly

"At most k distinct" is monotonic: if a window qualifies, every window inside it does too. "Exactly k" is not, so
adding `right - left` whenever the window has k distinct values also counts the windows inside it with fewer:
`[1, 2, 1, 2, 3]` with k = 2 reports 11 instead of 7. Count "at most k" minus "at most k - 1".

Seen in: `toolbox/slidingwindow/CountingWindows.kt`

**Wrong**
```kotlin
// [1, 2, 1, 2, 3], k = 2 -> 11
right++
if (frequencies.size == k) totalCount += right - left
```

**Correct**
```kotlin
// [1, 2, 1, 2, 3], k = 2 -> 7
fun countExactlyKDistinct(nums: IntArray, k: Int) =
    countAtMostKDistinct(nums, k) - countAtMostKDistinct(nums, k - 1)
```

## 12. Reusing the "needed" map instead of copying it

`val remaining = needed` doesn't copy the map, both names point to the same object. The first start index uses up
the counts, and every later start index starts with an already used-up map: `"barfoothefoobarman"` with
`["foo", "bar"]` reports `[0]` instead of `[0, 9]`.

Seen in: `questions/slidingwindow/concatenation_of_all_words/solution/ConcatenationOfAllWordsChunkScan.kt`

**Wrong**
```kotlin
// "barfoothefoobarman", ["foo", "bar"] -> [0]
for (start in 0..s.length - totalLen) {
    val remaining = needed
    // ... use up remaining[word] for each word ...
}
```

**Correct**
```kotlin
// "barfoothefoobarman", ["foo", "bar"] -> [0, 9]
for (start in 0..s.length - totalLen) {
    val remaining = needed.toMutableMap()
    // ... use up remaining[word] for each word ...
}
```

## 13. Sliding over values without removing duplicates

When the window runs over *sorted values* instead of positions, each value can only be kept once. Without
`distinct()`, a duplicate counts as a value we can keep, although one copy has to be replaced:
`[1, 2, 2, 3]` reports 0 operations instead of 1.

Seen in: `toolbox/slidingwindow/MaximumWindow.kt`,
`questions/slidingwindow/make_array_continuous/solution/MakeArrayContinuousSlidingWindow.kt`

**Wrong**
```kotlin
// [1, 2, 2, 3] -> 0
val sorted = nums.sorted()
while (right < sorted.size) {
    val canGrow = sorted[right] - sorted[left] <= nums.size - 1
    if (canGrow) {
        right++
        most = maxOf(most, right - left)
    } else {
        left++
    }
}
return nums.size - most
```

**Correct**
```kotlin
// [1, 2, 2, 3] -> 1
val sorted = nums.distinct().sorted()
while (right < sorted.size) {
    val canGrow = sorted[right] - sorted[left] <= nums.size - 1
    if (canGrow) {
        right++
        most = maxOf(most, right - left)
    } else {
        left++
    }
}
return nums.size - most
```

## 14. Stepping by word length from index 0 only

With fixed-length tokens, the window moves `wordLen` characters at a time. Starting only at index 0 misses every
match that doesn't start at a multiple of `wordLen`: `"afoobar"` with `["foo", "bar"]` reports `[]` instead of
`[1]`. Run one window per offset `0 until wordLen`.

Seen in: `questions/slidingwindow/concatenation_of_all_words/solution/ConcatenationOfAllWordsSlidingWindow.kt`

**Wrong**
```kotlin
// "afoobar", ["foo", "bar"] -> []
for (start in 0..s.length - totalLen step wordLen) {
    if (isConcatenation(s, start, words)) result.add(start)
}
```

**Correct**
```kotlin
// "afoobar", ["foo", "bar"] -> [1]
for (offset in 0 until wordLen) {
    for (start in offset..s.length - totalLen step wordLen) {
        if (isConcatenation(s, start, words)) result.add(start)
    }
}
```

## 15. Ignoring the tie-break

When the problem defines how to break ties, the comparison has to implement it. With `<=`, a later range of the same
width replaces the earlier one; but for equal widths, the range with the smaller start wins: `[[1, 10], [2, 11]]`
reports `[10, 11]` instead of `[1, 2]`.

Seen in: `questions/slidingwindow/smallest_range_k_lists/solution/SmallestRangeKListsSlidingWindow.kt`

**Wrong**
```kotlin
// [[1, 10], [2, 11]] -> [10, 11]
if (curRight - curLeft <= bestRight - bestLeft) {
    bestLeft = curLeft
    bestRight = curRight
}
```

**Correct**
```kotlin
// [[1, 10], [2, 11]] -> [1, 2]
val width = curRight - curLeft
val bestWidth = bestRight - bestLeft
if (width < bestWidth || (width == bestWidth && curLeft < bestLeft)) {
    bestLeft = curLeft
    bestRight = curRight
}
```
