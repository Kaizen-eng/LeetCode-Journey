class Solution:

    def countValidWords(self, sentence: str) -> int:
        tokens = sentence.split()
        count = 0

        for token in tokens:
            if self.isValid(token):
                count += 1

        return count

    def isValid(self, token: str) -> bool:
        hyphen_count = 0
        punctuation_count = 0
        n = len(token)

        for i, ch in enumerate(token):

            if 'a' <= ch <= 'z':
                continue

            elif ch == '-':
                hyphen_count += 1

                if hyphen_count > 1 or i == 0 or i == n - 1:
                    return False

                if not ('a' <= token[i - 1] <= 'z') or \
                   not ('a' <= token[i + 1] <= 'z'):
                    return False

            elif ch in '!.,':
                punctuation_count += 1

                if punctuation_count > 1 or i != n - 1:
                    return False

            else:
                return False

        return True
