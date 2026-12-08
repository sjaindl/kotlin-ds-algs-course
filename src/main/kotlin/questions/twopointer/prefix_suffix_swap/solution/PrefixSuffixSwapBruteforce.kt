package questions.twopointer.prefix_suffix_swap.solution

/*
Moving the prefix to the back is a left rotation by p = n / 3. Rotate left by one character p times: save the first
character, shift all others one position to the left and put the saved one at the end.

n: length of text
T: O(n²) (p = n / 3 rotations of n characters)
S: O(1) besides the char array

p = n / 3
repeat p times:
    first = elements[0]
    for i in 1 until n:
        elements[i - 1] = elements[i]
    elements[n - 1] = first
 */

fun prefixSuffixSwapBruteforce(text: String): String {
    val elements = text.toCharArray()
    val partLength = text.length / 3

    repeat(partLength) {
        val first = elements[0]
        for (index in 1 until elements.size) {
            elements[index - 1] = elements[index]
        }
        elements[elements.size - 1] = first
    }

    return elements.concatToString()
}
