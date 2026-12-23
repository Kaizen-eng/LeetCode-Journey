class Solution:

    def maximumDifference(self, nums: List[int]) -> int:

        max_difference = -1

        for i in range(len(nums)):

            for j in range(i + 1, len(nums)):

                if nums[i] < nums[j]:

                    max_difference = max(
                        max_difference,
                        nums[j] - nums[i]
                    )

        return max_difference
