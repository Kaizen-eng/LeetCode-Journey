class Solution:
    def minimizedStringLength(self, s: str) -> int:

        # Step 1: Sort the characters
        arr = sorted(s)

        # Step 2: Count distinct characters
        count = 1

        for i in range(1, len(arr)):

            if arr[i] != arr[i - 1]:
                count += 1

        return count
