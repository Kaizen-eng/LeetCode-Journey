"""
LeetCode 1576 - Replace All ?'s to Avoid Consecutive Repeating Characters

Day 482 | Difficulty: Easy
Approach: Greedy + List

Time Complexity: O(n)
Auxiliary Space: O(1)
Total Space: O(n)
"""

class Solution:
    def modifyString(self, s: str) -> str:

        arr = list(s)

        for i in range(len(arr)):

            if arr[i] == '?':

                for ch in 'abcdefghijklmnopqrstuvwxyz':

                    if (i == 0 or arr[i - 1] != ch) and \
                       (i == len(arr) - 1 or arr[i + 1] != ch):

                        arr[i] = ch
                        break

        return ''.join(arr)
