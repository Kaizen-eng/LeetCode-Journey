class Solution:

    def halvesAreAlike(self, s: str) -> bool:

        a_count = 0
        b_count = 0
        mid = len(s) // 2

        for char in range(mid):
            if s[char].lower() in "aeiou":
                a_count += 1

        for char in range(mid, len(s)):
            if s[char].lower() in "aeiou":
                b_count += 1

        return a_count == b_count
