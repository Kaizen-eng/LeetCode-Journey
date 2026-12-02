class Solution:
    def checkIfPangram(self, sentence: str) -> bool:

        alphabet = [False] * 26
        count = 0

        for ch in sentence:
            index = ord(ch) - ord('a')

            if not alphabet[index]:
                alphabet[index] = True
                count += 1

            if count == 26:
                return True

        return False
