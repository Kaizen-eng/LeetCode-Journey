class Solution:

    def percentageLetter(self, s: str, letter: str) -> int:

        count = 0

        for i in s:

            if i == letter:
                count += 1

        if count == 0:
            return 0

        percentage = (count / len(s)) * 100

        return int(percentage)
