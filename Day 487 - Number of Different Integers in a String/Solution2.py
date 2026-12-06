# Approach : HashSet + Manual Normalization

class Solution:
  
    def numDifferentIntegersManual(self, word: str) -> int:

        nums = set()
        i = 0

        while i < len(word):

            if not word[i].isdigit():
                i += 1
                continue

            start = i

            while i < len(word) and word[i].isdigit():
                i += 1

            first = start

            while first < i and word[first] == '0':
                first += 1

            if first == i:
                first = i - 1

            nums.add(word[first:i])

        return len(nums)
