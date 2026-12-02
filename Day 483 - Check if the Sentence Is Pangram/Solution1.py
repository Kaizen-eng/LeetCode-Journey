class Solution:
    def checkIfPangram(self, sentence: str) -> bool:

        alphabet = [False] * 26

        for ch in sentence:
            alphabet[ord(ch) - ord('a')] = True

        return all(alphabet)
