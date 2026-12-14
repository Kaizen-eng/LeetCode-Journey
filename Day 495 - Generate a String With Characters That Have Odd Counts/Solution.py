# LeetCode 1374. Generate a String With Characters That Have Odd Counts
# Difficulty: Easy
# Day: 495


# Approach 1: Direct String Construction

class Solution:
    def generateTheString(self, n: int) -> str:
        if n % 2 == 0:
            return "a" * (n - 1) + "b"

        return "a" * n


# Approach 2: List Construction

class Solution2:
    def generateTheString(self, n: int) -> str:
        result = ['a'] * n

        if n % 2 == 0:
            result[-1] = 'b'

        return ''.join(result)
