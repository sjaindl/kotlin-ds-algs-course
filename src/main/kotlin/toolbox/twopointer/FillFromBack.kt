package toolbox.twopointer

/*
Fill from the back
When the result is written into the same array that still holds unread input, writing from the front can overwrite
values before they are read. Writing from the back into free space avoids that: the largest values go to the end
first, and the write position always stays at or behind the unread values.

When to reach for it: merging into an array that has a free tail (LeetCode 88), or any in-place result that is at
least as long as the part of the input it replaces.

Seen in:
    lectures/two_pointers/03_same_direction.md     merge sorted arrays from the back

Kotlin: when nums2 runs out first, the rest of nums1 is already in place; when nums1 runs out first, copy the rest
of nums2 (copyInto, or the loop below).

mergeInto([1, 3, 5, 0, 0], m = 3, [2, 4]):
write 4: max(5, 4) = 5; write 3: max(3, 4) = 4; write 2: max(3, 2) = 3; write 1: 2; nums1 done -> [1, 2, 3, 4, 5]

n: m + nums2.size
T: O(m + nums2.size)
S: O(1)
 */

// merges the sorted nums2 into the sorted first m elements of nums1, which has room for nums2.size more
fun mergeInto(nums1: IntArray, m: Int, nums2: IntArray) {
    var i = m - 1
    var j = nums2.size - 1
    var write = m + nums2.size - 1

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
}
