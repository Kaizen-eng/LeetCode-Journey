# LeetCode 1668: Maximum Repeating Substring
# Day 493 | Difficulty: Easy


class Solution:

    # Approach 1: Repeated Concatenation
    # Time: O(kn + k²m)
    # Space: O(km)

    def maxRepeating1(self, sequence: str, word: str) -> int:

        repeated = ""
        count = 0

        while repeated + word in sequence:
            repeated += word
            count += 1

        return count


    # Approach 2: Maximum-Bound Search
    # Time: O(k(n + km))
    # Space: O(km)

    def maxRepeating2(self, sequence: str, word: str) -> int:

        max_count = len(sequence) // len(word)

        for k in range(max_count, 0, -1):

            if word * k in sequence:
                return k

        return 0
