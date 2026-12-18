
class Solution:
    def capitalizeTitle(self, title: str) -> str:

        lower = title.lower()
        result = []

        start = 0

        for i in range(len(lower)):

            if i == len(lower) - 1 or lower[i + 1] == ' ':

                length = i - start + 1

                for j in range(start, i + 1):

                    ch = lower[j]

                    if j == start and length >= 3:
                        ch = ch.upper()

                    result.append(ch)

                if i != len(lower) - 1:
                    result.append(' ')

                start = i + 2

        return ''.join(result)
