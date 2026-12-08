package questions.twopointer.shift_word_back.solution

/*
Move the word's characters to the back one at a time: find the next matching character, save it, shift everything
after it one step to the left and put it into the last cell. The characters moved before shift left too, so they
stay in order in front of the new one.

sentence = seekers, word = eke
move e (index 1): s e k e r s | e
move k (index 2): s e e r s | e k
move e (index 2): s e r s | e k e --> Result

n: length of sentence, w: length of word
T: O(n · w), O(n²) when the word is about as long as the sentence
S: O(1) besides the char array

index = 0
for each character c of word:
    while elements[index] != c:
        index++
    shift elements[index + 1 until n] one step left
    elements[n - 1] = c
 */

fun shiftWordToBackBruteforce(sentence: String, word: String): String {
    val elements = sentence.toCharArray()
    var index = 0

    for (char in word) {
        while (elements[index] != char) {
            index++
        }
        for (shift in index + 1 until elements.size) {
            elements[shift - 1] = elements[shift]
        }
        elements[elements.size - 1] = char
    }

    return elements.concatToString()
}
