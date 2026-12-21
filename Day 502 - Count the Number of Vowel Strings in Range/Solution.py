"""
LeetCode 2586: Count the Number of Vowel Strings in Range
Day 502 — Easy

Approach: Single Pass Traversal
Time Complexity: O(right - left + 1)
Auxiliary Space: O(1)
"""

class Solution:

    def vowelStrings(self, words, left, right):

        vowels = "aeiou"
        count = 0

        for i in range(left, right + 1):

            word = words[i]

            if word[0] in vowels and word[-1] in vowels:
                count += 1

        return count
