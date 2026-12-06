# Approach : HashSet + String Normalization

class Solution:

    def numDifferentIntegers(self, word: str) -> int:

        nums = set()
        i = 0

        while i < len(word):

            if word[i].isdigit():

                start = i

                while i < len(word) and word[i].isdigit():
                    i += 1

                num = word[start:i].lstrip('0') or '0'

                nums.add(num)

            else:
                i += 1

        return len(nums)
