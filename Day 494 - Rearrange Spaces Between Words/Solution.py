class Solution:
    def reorderSpaces(self, text: str) -> str:

        spaces = text.count(' ')

        words = text.split()

        if len(words) == 1:
            return words[0] + ' ' * spaces

        gaps = len(words) - 1

        spaces_per_gap = spaces // gaps
        extra_spaces = spaces % gaps

        str2 = []

        for i in range(len(words)):

            str2.append(words[i])

            if i < gaps:
                str2.append(' ' * spaces_per_gap)

        str2.append(' ' * extra_spaces)

        return ''.join(str2)
