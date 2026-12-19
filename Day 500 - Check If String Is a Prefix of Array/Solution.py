class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        index = 0

        for word in words:
            for char in word:

                if index >= len(s) or s[index] != char:
                    return False

                index += 1

            if index == len(s):
                return True

        return False
