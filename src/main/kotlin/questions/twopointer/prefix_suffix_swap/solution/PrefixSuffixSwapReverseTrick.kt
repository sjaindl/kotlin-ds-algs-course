package questions.twopointer.prefix_suffix_swap.solution

/*
Reversing the whole text brings the prefix to the back (but in reverse order). Reversing both parts again restores
their original order. Each reverse is two converging pointers that swap and move inward.

text = 123456789, p = 3
Original text                        : 123456789
After reversing all characters       : 987654321
After reversing the first 2p chars   : 456789321
After reversing the last p chars     : 456789123 --> Result

n: length of text
T: O(n)
S: O(1) besides the char array

p = n / 3
reverse(0, n - 1)
reverse(0, 2p - 1)
reverse(2p, n - 1)

reverse(from, to):
    while from < to:
        swap elements[from] and elements[to]
        from++, to--
 */

fun prefixSuffixSwapReverseTrick(text: String): String {
    val elements = text.toCharArray()
    val partLength = text.length / 3

    reverse(elements, 0, text.length - 1)
    reverse(elements, 0, 2 * partLength - 1)
    reverse(elements, 2 * partLength, text.length - 1)

    return elements.concatToString()
}

private fun reverse(arr: CharArray, from: Int, to: Int) {
    var left = from
    var right = to
    while (left < right) {
        val temp = arr[left]
        arr[left] = arr[right]
        arr[right] = temp
        left++
        right--
    }
}
