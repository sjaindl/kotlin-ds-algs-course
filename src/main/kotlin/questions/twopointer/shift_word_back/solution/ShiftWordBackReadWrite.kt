package questions.twopointer.shift_word_back.solution

/*
A read and a write pointer walk through the sentence, and a third pointer walks through the word. Every character
is copied to the write position; the write pointer only moves on when the character isn't the next one of the word.
So the remaining characters end up packed at the front, in order, and the word is written into the last cells.

sentence = seekers, word = eke
reader 0 's': keep      -> s
reader 1 'e': word[0]   -> skip
reader 2 'e': keep      -> s e
reader 3 'k': word[1]   -> skip
reader 4 'e': word[2]   -> skip
reader 5 'r': keep      -> s e r
reader 6 's': keep      -> s e r s
write word to the back  -> s e r s e k e --> Result

n: length of sentence, w: length of word
T: O(n + w) = O(n)
S: O(1) besides the char array

wordIndex = 0, writer = 0
for reader in 0 until n:
    elements[writer] = elements[reader]
    if wordIndex < w and elements[reader] == word[wordIndex]:
        wordIndex++
    else:
        writer++
copy word into elements[n - w until n]
 */

fun shiftWordToBackReadWrite(sentence: String, word: String): String {
    var wordIndex = 0
    var reader = 0
    var writer = 0

    val elements = sentence.toCharArray()

    while (reader < elements.size) {
        elements[writer] = elements[reader]

        if (wordIndex < word.length && elements[reader] == word[wordIndex]) {
            reader++
            wordIndex++
        } else {
            reader++
            writer++
        }
    }

    for (index in word.indices) {
        val arrIndex = sentence.length - word.length + index
        elements[arrIndex] = word[index]
    }

    return elements.concatToString()
}
