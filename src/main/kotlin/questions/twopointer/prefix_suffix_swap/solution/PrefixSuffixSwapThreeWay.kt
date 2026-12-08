package questions.twopointer.prefix_suffix_swap.solution

/*
Three pointers walk through the three parts side by side. At every step, the three characters at the same offset
rotate: the middle one moves to the prefix, the suffix one to the middle and the prefix one to the suffix.

text = 123456789, p = 3
offset 0: 1 4 7 -> 4 7 1 : 423756189
offset 1: 2 5 8 -> 5 8 2 : 453786129
offset 2: 3 6 9 -> 6 9 3 : 456789123 --> Result

n: length of text
T: O(n)
S: O(1) besides the char array

p = n / 3
prefix = 0, center = p, suffix = 2p
while prefix < p:
    temp = elements[suffix]
    elements[suffix++] = elements[prefix]
    elements[prefix++] = elements[center]
    elements[center++] = temp
 */

fun prefixSuffixSwapThreeWay(text: String): String {
    val partLength = text.length / 3
    var prefixIndex = 0
    var centerIndex = partLength
    var suffixIndex = 2 * partLength
    val elements = text.toCharArray()

    while (prefixIndex < partLength) {
        val temp = elements[suffixIndex]
        elements[suffixIndex++] = elements[prefixIndex]
        elements[prefixIndex++] = elements[centerIndex]
        elements[centerIndex++] = temp
    }

    return elements.concatToString()
}
