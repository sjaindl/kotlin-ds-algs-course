package questions.twopointer.shift_word_back

/*
Shift Word to Back (Medium)

You are given a string sentence and a string word. The characters of word appear in sentence in the exact same
relative order, though not necessarily contiguously. Move all characters that belong to word to the back, in their
original order, while all remaining characters stay at the front in their original relative order.

The characters of word are matched from left to right: each character of word belongs to the first matching
character of sentence after the previous match.

Work in place on a char array of sentence: apart from that array, use only O(1) extra space.

Example 1:
Input: sentence = "seekers", word = "eke"
Output: "serseke"
Explanation: The word's characters are the e at index 1, the k at index 3 and the e at index 4. The remaining
characters 's', 'e', 'r', 's' stay in front; 'e', 'k', 'e' are shifted to the back.

Example 2:
Input: sentence = "banana", word = "an"
Output: "banaan"
Explanation: The first a and the n after it belong to the word. The remaining "bana" stays in front.

Example 3:
Input: sentence = "hello", word = "hello"
Output: "hello"

Constraints:
0 <= word.length <= sentence.length <= 10^5
word is a subsequence of sentence.
sentence and word consist of printable ASCII characters.

Your turn! Implement shiftWordToBack below, then check it with ShiftWordBackTest or ShiftWordBackRunner.

n: length of sentence
T: ?
S: ?
 */

fun shiftWordToBack(sentence: String, word: String): String {
    TODO("Your solution here")
}
