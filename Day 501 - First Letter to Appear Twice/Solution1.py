
class Solution:

    # Approach 1: Brute Force
    # Time: O(n²) | Space: O(1)

    def repeatedCharacterBruteForce(self, s: str) -> str:

        for i in range(len(s)):

            for j in range(i):

                if s[i] == s[j]:
                    return s[i]

        return ' '
