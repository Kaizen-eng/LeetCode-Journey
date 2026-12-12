# LeetCode 1668: Maximum Repeating Substring
# Day 493 | Difficulty: Easy


class Solution:

    # Approach 3: Dynamic Programming
    # Time: O(nm)
    # Space: O(n)

    def maxRepeating1(self, sequence: str, word: str) -> int:

        n = len(sequence)
        m = len(word)

        dp = [0] * (n + 1)
        max_count = 0

        for i in range(m, n + 1):

            if sequence[i - m:i] == word:

                dp[i] = dp[i - m] + 1

                max_count = max(max_count, dp[i])

        return max_count


    # Approach 4: Greedy String Matching
    # Time: O(n²)
    # Space: O(1)

    def maxRepeating2(self, sequence: str, word: str) -> int:

        n = len(sequence)
        m = len(word)

        max_count = 0

        for i in range(n):

            count = 0
            j = i

            while sequence.startswith(word, j):
                count += 1
                j += m

            max_count = max(max_count, count)

        return max_count
