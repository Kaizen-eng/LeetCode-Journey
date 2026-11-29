# Approach : Frequency Counting

class Solution:

    def largeGroupPositions(self, s: str) -> list[list[int]]:

        result = []
        n = len(s)

        start = 0
        count = 1

        for i in range(1, n + 1):

            if i < n and s[i] == s[i - 1]:
                count += 1

            else:

                if count >= 3:
                    result.append([start, i - 1])

                start = i
                count = 1

        return result
