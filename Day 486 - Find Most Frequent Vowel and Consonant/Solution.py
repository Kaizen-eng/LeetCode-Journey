class Solution:
    def maxFreqSum(self, s: str) -> int:

        is_vowel = [False] * 26

        for ch in "aeiou":
            is_vowel[ord(ch) - ord('a')] = True

        freq = [0] * 26

        max_vowel = 0
        max_consonant = 0

        for ch in s:

            index = ord(ch) - ord('a')
            freq[index] += 1

            if is_vowel[index]:
                max_vowel = max(max_vowel, freq[index])
            else:
                max_consonant = max(max_consonant, freq[index])

        return max_vowel + max_consonant
