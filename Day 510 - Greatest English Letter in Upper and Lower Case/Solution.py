class Solution:

    def greatestLetter(self, s: str) -> str:

        chars = set(s)

        for code in range(ord('Z'), ord('A') - 1, -1):

            upper = chr(code)
            lower = upper.lower()

            if upper in chars and lower in chars:
                return upper

        return ""
