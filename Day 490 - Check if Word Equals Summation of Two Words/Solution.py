class Solution:
    def isSumEqual(self, firstWord: str, secondWord: str, targetWord: str) -> bool:

        def convert(word):
            value = 0

            for ch in word:
                value = value * 10 + (ord(ch) - ord('a'))

            return value

        return convert(firstWord) + convert(secondWord) == convert(targetWord)
