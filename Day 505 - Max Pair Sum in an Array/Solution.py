class Solution:
    def maxSum(self, nums: List[int]) -> int:
        max_values = [-1] * 10
        ans = -1

        for num in nums:
            largest_digit = max(map(int, str(num)))

            if max_values[largest_digit] != -1:
                ans = max(
                    ans,
                    num + max_values[largest_digit]
                )

            max_values[largest_digit] = max(
                max_values[largest_digit],
                num
            )

        return ans
